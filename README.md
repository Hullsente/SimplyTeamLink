# SimplyTeamLink

轻量、简单地使用队伍间通信，以及队长的逻辑处理

## 项目介绍

SimplyTeamLink是一个使用Java语言开发的轻量化队伍通信项目，为了让开发者通过调用创建队伍，加入连接，队员管理等相关方法来简单快速进行通信，并在消息传递建立间定义自己的格式和处理方式

## 项目功能

- [1]更自由的*队伍创建

- [2]更自由的*加入队伍
- [3]指定断开链接

- [4]成员与队长的通信

- [5]自动的线程管理
- [6]自定义消息格式与内容
- [7]自动处理自定义消息内容
- [8]通信与线程的异常处理（除了加入队伍IP与端口不存在的情况）

*注：“自由的”是通过多次实例化相同类达成的效果*

## 运行环境

Java 25

## 快速开始

步骤：首先要，其次要

```java

暂时略过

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

