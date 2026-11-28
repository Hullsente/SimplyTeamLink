package com.cxk06602.team;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.server.OwnerServer;

import java.util.Set;

/**
 * @apiNote 队长队伍类。对创建的队伍进行操作
 */
public class TeamOwner {
    ///业务逻辑字段——所有者
    private OwnerServer server;

    /**
     * @apiNote 使用指定的端口开设队伍
     * @param port 指定的端口
     */
    public TeamOwner(int port){
        server = new OwnerServer(port);
    }
    /**
     * @apiNote 使用随机的端口开设队伍
     */
    public TeamOwner(){
        this(0);
    }

    /**
     * @apiNote 加入某个队伍
     * @param id 设置id
     * @param ip 设置要链接的ip
     * @param port 设置要链接的端口号
     * @return 是否加入成功
     */
    @Deprecated
    public boolean join(int id, String ip, int port){
        return true;
    }

    /**
     * @apiNote 加入某个队伍。随机分配可用id
     * @param ip 设置要链接的ip
     * @param port 设置要链接的端口号
     * @return 是否加入成功
     */
    @Deprecated
    public boolean join(String ip, int port){
        return true;
    }

    /**
     * @apiNote 指定端口创建房间
     * @param port 设置要链接的端口号
     */
    public void create(int port){
        server = new OwnerServer(port);
    }
    /**
     * @apiNote 随机端口创建房间
     */
    public void create(){
        create(0);
    }

    /**
     * @apiNote 解散队伍
     */
    public void disband(){
        if(isDisband()){
            throw new RuntimeException("Team was disbanded");
        }
        server.disband();
        server = null;
    }
    public boolean isDisband(){
        return server == null || server.isDisband();
    }
    /**
     * @apiNote 发送消息
     * @param message 发送的消息
     */
    public void sendMessage(Message message){
        server.sendMessage(message);
    }
    /**
     * @apiNote 获得消息。如果没有消息则阻塞。应该使用setMessageHandling()
     * @return 获取道德信息
     */
    @Deprecated
    public Message getMessage(){
        return server.getMessage();
    }

    /**
     * @apiNote 设置收到消息的自定义处理方式
     * @param handling 处理逻辑。可以函数式编程，但是极力推荐配合策略模式写一个类
     */
    public void setMessageHandling(Handleable handling){
        //调用OwnerServer的setMessageHandling
        server.setMessageHandling(handling);
    }
    /**
     * @apiNote 断开指定人的链接
     * @param threadId 想要断开链接的
     */
    public void disconnect(int threadId){
        server.disconnect(threadId);
    }

    /**
     * @apiNote 获得链接数量
     * @return 链接数量
     */
    public int getConnectionCount(){
        return server.getAllConnectionId().size();
    }

    /**
     * @apiNote 获得所有的链接id
     * @return 保存的所有的链接id
     */
    public Set<Integer> getAllConnectionId(){
        return server.getAllConnectionId();
    }
    /**
     * @apiNote 获得端口
     */
    public int getPort(){
        if(isDisband())throw new RuntimeException("Team was disbanded");
        return server.getPort();
    }
}
