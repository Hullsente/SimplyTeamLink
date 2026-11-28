package com.cxk06602.test;

import com.cxk06602.model.Message;
import com.cxk06602.team.Team;
import com.cxk06602.team.TeamOwner;

import java.util.Scanner;

public class Test {
    static class Community implements com.cxk06602.interface_.Message {
        public static final int NULL_CODE = 0;
        public static final int COMMUNICATION = 1;

        private int sendCode = NULL_CODE;
        private String content = null;

        public void setSendCode(int sendCode) {
            this.sendCode = sendCode;
        }
        public void setContent(String content){
            this.content = content;
        }

        public String getContent() {
            return content;
        }
    }
    static void main() throws InterruptedException {
        System.out.println("请输入想要成为的端（1服务端；2客户端，3客户端跳过接收直接发送）");
        switch (new Scanner(System.in).nextInt()){
            case 1->{
                System.out.println("服务端");
                TeamOwner teamOwner = new TeamOwner(15565);
                System.out.println("端口号：" + teamOwner.getPort());
                Community community = new Community();
                teamOwner.sendMessage(community);
                teamOwner.setMessageHandling(message -> {
                    if(message instanceof Community){
                        if(((Community) message).sendCode == 1)
                            System.out.println(((Community) message).getContent());
                    }
                });
                while(true){
                    Scanner scanner = new Scanner(System.in);
                    String next = scanner.nextLine();
                    if(next.equals("/disband")){
                        System.out.println("解散队伍");
                        teamOwner.disband();
                        continue;
                    }
                    if(next.equals("/create")){
                        System.out.println("创建队伍");
                        teamOwner.create(15565);
                        teamOwner.setMessageHandling(message -> {
                            if(message instanceof Community){
                                if(((Community) message).sendCode == 1)
                                    System.out.println(((Community) message).getContent());
                            }
                        });
                        continue;
                    }
                    if(next.equals("/kick")){
                        System.out.println("踢出队伍");
                        System.out.println("请选择想要踢出的id");
                        System.out.println(teamOwner.getAllConnectionId());
                        teamOwner.disconnect(scanner.nextInt());
                        continue;
                    }
                    if(teamOwner.isDisband()){
                        System.err.println("离开队伍了，不可发消息");
                        continue;
                    }
                    community = new Community();
                    community.setSendCode(Community.COMMUNICATION);
                    community.setContent(next);
                    teamOwner.sendMessage(community);
                }
            }
            case 2 ->{
                System.out.println("客户端");
                Team team = new Team();
                team.join("127.0.0.1", 15565);
                team.setMessageHandling(message -> {
                    if(message instanceof Community){
                        if(((Community) message).sendCode == 1) {
                            System.out.println(((Community) message).getContent());

                            Community community = new Community();
                            community.setSendCode(Community.COMMUNICATION);
                            community.setContent("Hello, owner!");

                            team.sendMessage(community);
                        }
                    }
                });
                Thread.sleep(5000);
                team.leave();
            }
            case 3->{
                System.out.println("客户端");
                Team team = new Team();
                team.join("127.0.0.1", 15565);
                Community community = new Community();
                community.setSendCode(Community.COMMUNICATION);
                community.setContent("Hello, owner!");
                team.setMessageHandling(message -> {
                    if(message instanceof Community){
                        if(((Community) message).sendCode == 1) {
                            System.out.println(((Community) message).getContent());
                        }
                    }
                });
                while(true){
                    Scanner scanner = new Scanner(System.in);
                    String next = scanner.nextLine();
                    if(next.equals("/exit")){
                        System.out.println("退出队伍");
                        team.leave();
                        continue;
                    }
                    if(next.equals("/join")){
                        System.out.println("加入队伍。请输入ip和端口");
                        String ip = scanner.nextLine();
                        int port = scanner.nextInt();
                        team.join(ip, port);
                        team.setMessageHandling(message -> {
                            if(message instanceof Community){
                                if(((Community) message).sendCode == 1) {
                                    System.out.println(((Community) message).getContent());
                                }
                            }
                        });
                        continue;
                    }
                    if(team.isLeave()){
                        System.err.println("离开队伍了，不可发消息");
                        continue;
                    }
                    community = new Community();
                    community.setSendCode(Community.COMMUNICATION);
                    community.setContent(next);
                    team.sendMessage(community);
                }
            }
        }
        System.out.println("主线程退出");
    }
}
