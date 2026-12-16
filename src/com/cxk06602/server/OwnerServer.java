package com.cxk06602.server;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.strategy.message.JoinerLeave;
import com.cxk06602.underlying.IdentityManage;
import com.cxk06602.underlying.MessageManage;
import com.cxk06602.underlying.OtherThreadManage;
import com.cxk06602.underlying.SocketThreadManage;

import java.util.Set;

/**
 * @apiNote 所有者（或是说队长）的服务类。主要处理功能业务逻辑
 */
public class OwnerServer {
    ///队伍是否解散
    private boolean disband;
    ///端口
    private final int port;
    ///id管理类
    private IdentityManage identityManage = new IdentityManage();
    ///消息管理类
    private MessageManage messageManage = new MessageManage();
    ///成员通讯线程管理类
    private SocketThreadManage socketThreadManage = new SocketThreadManage(messageManage, identityManage);
    ///非成员通讯线程管理类
    private OtherThreadManage otherThreadManage;


    /**
     * @apiNote 指定端口
     * @param port 端口号
     */
    public OwnerServer(int port){
        otherThreadManage = new OtherThreadManage(port, socketThreadManage, identityManage, messageManage);
        //准备策略
        otherThreadManage.addMessageStrategy(com.cxk06602.model.Message.NULL_CODE, msg -> {});
        otherThreadManage.addMessageStrategy(com.cxk06602.model.Message.LEAVE_TEAM_CODE, new JoinerLeave(identityManage, socketThreadManage));


        this.port = otherThreadManage.getLocalPort();
        disband = false;
    }

    /**
     * @apiNote 随机分配可用端口
     */
    public OwnerServer(){
        this(0);
    }

    /**
     * @apiNote 获取消息。在没有消息时是阻塞的
     * @return 返回获取到的消息
     */
    public Message getMessage(){
        return messageManage.get();
    }

    /**
     * @apiNote 发送消息
     * @param message 要发送的消息内容
     */
    public void sendMessage(Message message){
        socketThreadManage.sendMessage(message);
    }

    /**
     * @apiNote 发送消息
     * @param message 要发送的消息内容
     * @param id 要发送给的线程id
     */
    public void sendMessage(Message message, int id){
        socketThreadManage.sendMessage(message, id);
    }

    /**
     * @apiNote 队伍解散
     */
    public void disband() {
        com.cxk06602.model.Message<Object> message = new com.cxk06602.model.Message<>();
        message.setSendCode(com.cxk06602.model.Message.DISBAND_TEAM_CODE);
        sendMessage(message);

        socketThreadManage.removeAll();
        otherThreadManage.removeAll();
        identityManage.removeAll();
        messageManage.removeAll();

        socketThreadManage = null;
        otherThreadManage = null;
        identityManage = null;
        messageManage = null;

        setDisband(true);
    }

    /**
     * 加入队伍
     * @param id 加入所使用的id
     */
    public void join(int id){
    }

    /**
     * @apiNote 设置收到消息的自定义处理方式
     * @param handling 处理逻辑。可以函数式编程，但是极力推荐配合策略模式写一个类
     */
    public void setMessageHandling(Handleable handling){
        //在otherThreadManage遍历找到MessageHandingThread线程。需要新写一个方法
        otherThreadManage.setMessageHandling(handling);
    }

    /**
     * @apiNote 断开指定人的链接
     * @param id 想要断开链接的
     */
    public void disconnect(int id){
        com.cxk06602.model.Message<Object> message = new com.cxk06602.model.Message<>();
        message.setSendCode(com.cxk06602.model.Message.DISCONNECTED_CODE);
        sendMessage(message, id);

        socketThreadManage.remove(id);
        identityManage.remove(id);
    }

    public Set<Integer> getAllConnectionId(){
        return socketThreadManage.getAllConnectionId();
    }

    public boolean isDisband() {
        return disband;
    }

    public void setDisband(boolean disband) {
        this.disband = disband;
    }

    public int getPort(){
        return port;
    }
}
