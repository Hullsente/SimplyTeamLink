# SimplyTeamLink

轻量、简单地使用队伍间通信，以及队长的逻辑处理

## 项目介绍

SimplyTeamLink是一个使用Java语言开发的轻量化队伍通信项目，为了让开发者通过调用创建队伍，加入连接，队员管理等相关方法来简单快速进行通信，并在消息传递建立间定义自己的格式和处理方式

## 项目功能

- 1.更自由的*队伍创建

- 2.更自由的*加入队伍
- 3.指定断开链接

- 4.成员与队长的通信

- 5.自动的线程管理
- 6.自定义消息格式与内容
- 7.自动处理自定义消息内容
- 8.通信与线程的异常处理（除了加入队伍IP与端口不存在的情况）

**注：“自由的”是通过多次实例化相同类达成的效果*

## 运行环境

Java 25

## 快速开始

步骤：

1.首先要在[Releases · Hullsente/SimplyTeamLink](https://github.com/Hullsente/SimplyTeamLink/releases/)下载最新版jar包

2.在Idea新建一个测试项目

3.点击左上角的灰色四条横线（IDEA版本2026），点击Project Structure，在弹出的页面点击左边的Libraries，再点击这个栏的右边栏的加号，点击Java，选择刚才下载的jar包，然后点击Open，点击右下角的Apply，然后点OK

4.在src包下创建一个类，类名为QuickStart，把下面的代码直接复制进去

5.在运行配置里面打开多实例运行，然后点击运行两次

6.第一个运行实例输入1，第二个运行实例输入2（先服务端再客户端）

7.然后在运行实例1输入Hello, joiner!并回车

8.运行实例2打印Hello, joiner!，并输入Hello, owner!并回车

9.运行实例1打印Hello, owner!

10.两个运行实例可以随便输入，最终的效果类似于即时通讯

```java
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
    static class Communication implements Handleable {
        @Override
        public void handle(Message msg) {
            if(msg instanceof com.cxk06602.model.Message<?>)
                return;
            CommunityMessage message = (CommunityMessage)msg;//向下转型到自定义消息类型
            if(message.sendCode == CommunityMessage.COMMUNICATION){//判断是否是交流类型
                System.out.println(message.content);//打印
            }
        }
    }
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Communication communication = new Communication();//提前实例化要设置的自定义消息行为
        System.out.println("输入1创建队伍，输入2加入队伍");
        switch (scanner.nextInt()){
            case 1->{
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
            case 2->{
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
```

## 项目架构
### 目录图

```text
SimplyTeamLink
|
|
+-- src
|   |
|   +-- com.cxk06602
|       |
|       +-- interface_
|       |   |
|       |   +-- Handleable
|       |   +-- Manage
|       |   +-- Message
|       |   +-- OtherRunnable
|       |
|       +-- model
|       |   |
|       |   +-- ConnectionJoinerThread
|       |   +-- Message
|       |   +-- MessageHandlingThread
|       |   +-- SocketThread
|       |
|       +-- server
|       |   |
|       |   +-- OwnerServer
|       |   +-- Server
|       |
|       +-- strategy.message
|       |   |
|       |   +-- Disband
|       |   +-- Disconnected
|       |   +-- JoinerLeave
|       |
|       +-- team
|       |   |
|       |   +-- Team
|       |   +-- TeamOwner
|       |
|       +-- underlying
|       |   |
|       |   +-- IdentityManage
|       |   +-- MessageManage
|       |   +-- OtherThreadManage
|       |   +-- SocketThreadManage
|       |
|       +-- test
|           |
|           +-- QuickStart
|           +-- Test
|
+-- .gitignore
+-- LICENSE
+-- README.md
+-- SimplyTeamLink.iml

```

### 架构图

![](TeamLink架构工程文件.drawio.png)

## 适用场景

简单的小项目。例如联机五子棋，联机谁是卧底，联机大富翁等

绝对不适用于大项目，例如分布式，集群等

## API说明

### Team(class)

#### 构造器

| 方法名                    | 详细说明                                          |
| ------------------------- | ------------------------------------------------- |
| Team() {}                 | 什么都不做，不加入队伍                            |
| Team(String ip, int port) | new一个Server实例，然后链接（无法连接正常抛异常） |

#### 成员方法

| 方法名                                  | 返回值  | 详细说明                                           |
| --------------------------------------- | ------- | -------------------------------------------------- |
| join(String ip, int port)               | void    | 加入队伍。必须要ip和端口。必须离开队伍才可执行成功 |
| isLeave()                               | boolean | 是否已经离开队伍或还没加入队伍                     |
| leave()                                 | void    | 离开队伍。必须没有离开队伍才可执行成功。下同       |
| sendMessage(Message message)            | void    | 发送消息                                           |
| setMessageHandling(Handleable handling) | void    | 设置收到消息的自定义处理方式                       |

### TeamOwner(class)

#### 构造器

| 方法名              | 详细说明                                                     |
| ------------------- | ------------------------------------------------------------ |
| TeamOwner() {}      | 什么都不做，不创建队伍                                       |
| TeamOwner(int port) | new一个OwnerServer实例，并且OwnerServer在构造中创建队伍（如果端口不可用正常抛出异常） |

#### 成员方法

| 方法名                                  | 返回值       | 详细说明                                                     |
| --------------------------------------- | ------------ | ------------------------------------------------------------ |
| create(int port)                        | void         | 创建队伍。如果端口不可用正常抛出异常。。必须没有创建队伍才可执行成功 |
| create()                                | void         | 是否已经离开队伍或没加入队伍。必须没有创建队伍才可执行成功   |
| disband()                               | void         | 解散。必须没有离开队伍才可执行成功。下同                     |
| sendMessage(Message message)            | void         | 发送消息                                                     |
| setMessageHandling(Handleable handling) | void         | 设置收到消息的自定义处理方式                                 |
| isDisband()                             | boolean      | 是否已经解散或还没有创建队伍                                 |
| sendMessage(Message message)            | void         | 发送消息                                                     |
| setMessageHandling(Handleable handling) | void         | 设置收到消息的自定义处理方式                                 |
| disconnect(int threadId)                | void         | 断开连接                                                     |
| getConnectionCount()                    | int          | 获得链接数量。本质是调用getAllConnectionId()的size()方法     |
| getAllConnectionId                      | Set<Integer> | 获得所有的链接id                                             |
| getPort                                 | int          | 获取监听连接端口                                             |

### Handleable(interface)

#### 抽象方法

| 方法名                  | 返回值 | 详细说明                                                     |
| ----------------------- | ------ | ------------------------------------------------------------ |
| handle(Message message) | void   | 消息处理。推荐使用策略设计模式，上层没有对用户自定义的处理方式进行判断，也就是说需要自己写判断消息类型逻辑 |

### Message(interface)

接口说明：自定义消息类型，继承了序列化接口，可以实现此接口来自定义消息格式。这里推荐一个消息类具有发送代码，接收代码，消息内容，发送者，接收者，并且符合JavaBean的格式

## 项目贡献

本人能力极度有限，对于代码审查很具有挑战，如果能为这个微不足道的项目进行贡献我将会非常感激，基本所有的pr我都会通过并合并到主分支，当然我会尽力去代码审查的。
流程：先Fork仓库，然后在Fork的远程仓库上进行增删改，提交、推送等操作，最后发pr尝试合并

## 最后

这是我学习程序以来第一个开源项目的制作，希望这个项目能对和我一样的新手具有很大的帮助
