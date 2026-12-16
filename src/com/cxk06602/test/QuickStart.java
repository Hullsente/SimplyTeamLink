package com.cxk06602.test;

import com.cxk06602.interface_.Handleable;
import com.cxk06602.interface_.Message;
import com.cxk06602.team.Team;
import com.cxk06602.team.TeamOwner;

import java.util.Scanner;

public class QuickStart {
    //自定义消息格式
    static class CommunityMessage implements Message {
        public static final int COMMUNICATION = 1;//定义消息代码

        public int sendCode = 0;//消息的代码，也就是属于什么消息（这里举的例子是交流）
        public String content = null;//消息内容
    }
    //自定义消息行为
    static class Communication implements Handleable{
        @Override
        public void handle(Message msg) {
            if(msg instanceof com.cxk06602.model.Message<?>){
                return;
            }
            CommunityMessage message = (CommunityMessage)msg;//向下转型到自定义消息类型
            if(message.sendCode == CommunityMessage.COMMUNICATION){//判断是否是交流类型
                System.out.println(message.content);//打印
            }
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Communication communication = new Communication();//提前实例化要设置的自定义消息行为
        System.out.println("输入1创建队伍，输入2加入队伍");
        switch (scanner.nextInt()){
            case 1: {
                scanner.nextLine();//清空输入的缓冲区
                TeamOwner teamOwner = new TeamOwner(15565);//实例化时就创建队伍，这里端口固定为15565
                teamOwner.setMessageHandling(communication);//设置消息处理
                while(true){
                    String messageContent = scanner.nextLine();//从键盘中输入要发送的消息，并保存下来
                    CommunityMessage communityMessage = new CommunityMessage();//消息类实例化
                    communityMessage.content = messageContent;//设置消息内容为输入内容
                    communityMessage.sendCode = CommunityMessage.COMMUNICATION;//设置消息发送代码
                    teamOwner.sendMessage(communityMessage);//发送消息
                }
            }
            case 2: {
                scanner.nextLine();//清空输入的缓冲区
                Team team = new Team("127.0.0.1", 15565);//实例化时就加入队伍，这里固定为127.0.0.1:15565。如果没找到会抛异常
                team.setMessageHandling(communication);//设置消息处理
                while(true){
                    String messageContent = scanner.nextLine();//从键盘中输入要发送的消息，并保存下来
                    CommunityMessage communityMessage = new CommunityMessage();//消息类实例化
                    communityMessage.content = messageContent;//设置消息内容为输入内容
                    communityMessage.sendCode = CommunityMessage.COMMUNICATION;//设置消息发送代码
                    team.sendMessage(communityMessage);//发送消息
                }
            }
        }
    }
}
