package com.cxk06602.strategy.message;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.server.Server;
import com.cxk06602.underlying.IdentityManage;
import com.cxk06602.underlying.MessageManage;
import com.cxk06602.underlying.OtherThreadManage;
import com.cxk06602.underlying.SocketThreadManage;

/**
 * @apiNote 被断开链接的处理逻辑
 */
public class Disconnected implements Handleable {

    ///id管理类
    private IdentityManage identityManage;
    ///消息管理类
    private MessageManage messageManage;
    ///成员通讯线程管理类
    private SocketThreadManage socketThreadManage;
    ///非成员通讯的其他线程管理
    private OtherThreadManage otherThreadManage;
    ///成员服务
    private Server server;

    public Disconnected(IdentityManage identityManage, MessageManage messageManage, SocketThreadManage socketThreadManage, OtherThreadManage otherThreadManage, Server server) {
        this.identityManage = identityManage;
        this.messageManage = messageManage;
        this.socketThreadManage = socketThreadManage;
        this.otherThreadManage = otherThreadManage;
        this.server = server;
    }

    /**
     * 解散队伍。不用检验直接逻辑处理就行，因为上层用了策略模式
     * @param msg 消息
     */
    @Override
    public void handle(Message msg) {
        server.setLeave(true);

        otherThreadManage.removeAll();
        socketThreadManage.removeAll();
        identityManage.removeAll();
        messageManage.removeAll();

        //help G1
        otherThreadManage = null;
        socketThreadManage = null;
        identityManage = null;
        messageManage = null;
    }
}