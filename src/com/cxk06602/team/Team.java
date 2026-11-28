package com.cxk06602.team;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.server.Server;

/**
 * @apiNote 成员队伍类。对加入的队伍进行操作
 */
public class Team {
    ///业务逻辑字段——非所有者
    private Server server = null;

    /**
     * @apiNote 加入某个队伍
     * @param id 设置id
     * @param ip 设置要链接的ip
     * @param port 设置要链接的端口号
     * @return 是否加入成功
     */
    public boolean join(int id, String ip, int port){
        return true;
    }

    /**
     * @apiNote 加入某个队伍。随机分配可用id
     * @param ip 设置要链接的ip
     * @param port 设置要链接的端口号
     */
    public void join(String ip, int port){
        if(server == null || server.isLeave())server = new Server();
        else {
            throw new RuntimeException("Not leave team");
        }
        server.connect(ip, port);
    }

    /**
     * @apiNote 离开队伍
     */
    public void leave(){
        if(isLeave()){
            throw new RuntimeException("Team status is away");
        }
        server.disconnect();
        server = null;
    }

    /**
     * @apiNote 获得消息。如果没有消息则阻塞。未来通过设置处理方式来增加用户自己的逻辑
     * @return 获取道德信息
     */
    @Deprecated
    public Message getMessage(){
        return server.getMessage();
    }

    /**
     * @apiNote 发送消息
     * @param message 发送的消息
     */
    public void sendMessage(Message message){
        server.sendMessage(message);
    }

    /**
     * @apiNote 设置收到消息的自定义处理方式
     * @param handling 处理逻辑。可以函数式编程，但是极力推荐配合策略模式写一个类
     */
    public void setMessageHandling(Handleable handling){
        //调用server的setMessageHandling
        server.setMessageHandling(handling);
    }

    /**
     * @apiNote 是否已经离开队伍了
     */
    public boolean isLeave(){
        return server == null || server.isLeave();
    }
}
