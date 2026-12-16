package com.cxk06602.server;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.strategy.message.Disband;
import com.cxk06602.strategy.message.Disconnected;
import com.cxk06602.underlying.IdentityManage;
import com.cxk06602.underlying.MessageManage;
import com.cxk06602.underlying.OtherThreadManage;
import com.cxk06602.underlying.SocketThreadManage;

import java.io.IOException;
import java.net.Socket;

/**
 * @apiNote 加入者的服务类。主要处理功能业务逻辑
 */
public class Server {
    ///id管理类
    private IdentityManage identityManage = new IdentityManage();
    ///消息管理类
    private MessageManage messageManage = new MessageManage();
    ///成员通讯线程管理类
    private SocketThreadManage socketThreadManage = new SocketThreadManage(messageManage, identityManage);
    ///非成员通讯的其他线程管理
    private OtherThreadManage otherThreadManage = new OtherThreadManage(-1, socketThreadManage, identityManage, messageManage);
    ///是否退出
    private boolean leave = false;

    {
        //在一切开始前，先准备消息策略，也就是自动对（..model.Message）消息进行逻辑处理
        //注意：一定要清楚到底是谁受理请求，例如加入者离开队伍那就是OwnerServer类的实例处理，解散是Server类的实例处理
        otherThreadManage.addMessageStrategy(com.cxk06602.model.Message.NULL_CODE, msg -> {});
        otherThreadManage.addMessageStrategy(com.cxk06602.model.Message.DISBAND_TEAM_CODE, new Disband(identityManage, messageManage, socketThreadManage, otherThreadManage, this));
        otherThreadManage.addMessageStrategy(com.cxk06602.model.Message.DISCONNECTED_CODE, new Disconnected(identityManage, messageManage, socketThreadManage, otherThreadManage, this));
    }


    /**
     * @apiNote 建立与房主的链接
     * @param ip 链接的ip地址
     * @param port 端口号
     */
    public void connect(String ip, int port){
        try {
            Socket socket = new Socket(ip, port);
            socketThreadManage.add(socket);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @apiNote 断开链接
     */
    public void disconnect(){
        //注意：先发送消息，到底是怎么退的，例如被踢（只是举例子，没做权限前不该在这里发送踢人）
        com.cxk06602.model.Message<String> message = new com.cxk06602.model.Message<>();
        message.setSendCode(com.cxk06602.model.Message.LEAVE_TEAM_CODE);
        message.setContent("disconnect");
        socketThreadManage.sendMessage(message);

        socketThreadManage.removeAll();
        otherThreadManage.removeAll();
        messageManage.removeAll();
        identityManage.removeAll();

        socketThreadManage = null;
        otherThreadManage = null;
        messageManage = null;
        identityManage = null;

        leave = true;
    }

    /**
     * @apiNote 发送消息
     * @param message 要发送的消息内容
     */
    public void sendMessage(Message message){
        socketThreadManage.sendMessage(message);
    }

    /**
     * @apiNote 获取消息。在没有消息时是阻塞的
     * @return 返回获取到的消息
     */
    public Message getMessage(){
        return messageManage.get();
    }

    /**
     * @apiNote 设置收到消息的自定义处理方式
     * @param handling 处理逻辑。可以函数式编程，但是极力推荐配合策略模式写一个类
     */
    public void setMessageHandling(Handleable handling){
        //在otherThreadManage遍历找到MessageHandingThread线程。需要新写一个方法
        otherThreadManage.setMessageHandling(handling);
    }

    public boolean isLeave() {
        return leave;
    }

    public void setLeave(boolean leave) {
        this.leave = leave;
    }
}
