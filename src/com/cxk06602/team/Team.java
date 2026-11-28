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

    public Team() {}

    public Team(String ip, int port) {
        server = new Server();
        server.connect(ip, port);
    }

    /**
     * @apiNote 加入某个队伍。随机分配可用id
     * @param ip 设置要链接的ip
     * @param port 设置要链接的端口号
     */
    public void join(String ip, int port){
        if(isLeave())
            server = new Server();
        else
            throw new RuntimeException("Not leave team");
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
     * @apiNote 发送消息
     * @param message 发送的消息
     */
    public void sendMessage(Message message){
        if(isLeave()){
            throw new RuntimeException("Team status is away");
        }
        server.sendMessage(message);
    }

    /**
     * @apiNote 设置收到消息的自定义处理方式
     * @param handling 处理逻辑。可以函数式编程，但是极力推荐配合策略模式写一个类
     */
    public void setMessageHandling(Handleable handling){
        //调用server的setMessageHandling
        if(isLeave()){
            throw new RuntimeException("Team status is away");
        }
        server.setMessageHandling(handling);
    }

    /**
     * @apiNote 是否已经离开队伍了
     */
    public boolean isLeave(){
        return server == null || server.isLeave();
    }
}
