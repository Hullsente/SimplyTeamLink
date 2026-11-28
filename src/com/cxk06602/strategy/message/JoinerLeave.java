package com.cxk06602.strategy.message;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.underlying.IdentityManage;
import com.cxk06602.underlying.SocketThreadManage;

/**
 * @apiNote 加入者主动离开的处理逻辑
 */
public class JoinerLeave implements Handleable {

    ///id管理类
    private IdentityManage identityManage;
    ///成员通讯线程管理类
    private SocketThreadManage socketThreadManage;

    public JoinerLeave(IdentityManage identityManage, SocketThreadManage socketThreadManage) {
        this.identityManage = identityManage;
        this.socketThreadManage = socketThreadManage;
    }
    /**
     * 离开队伍。不用检验直接逻辑处理就行，因为上层用了策略模式
     * @param msg 消息
     */
    @Override
    public void handle(Message msg) {
        int threadId = ((com.cxk06602.model.Message<?>) msg).getFromThreadId();
        identityManage.remove(threadId);
        socketThreadManage.remove(threadId);
    }
}
