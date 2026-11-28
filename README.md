# SimplyTeamLink

轻量、简单地使用队伍间通信，以及队长的逻辑处理

## 项目介绍

SimplyTeamLink是一个使用Java语言开发的轻量化队伍通信项目，为了让开发者通过调用创建队伍，加入连接，队员管理等相关方法来简单快速进行通信，并在消息传递建立间定义自己的格式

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

## 快速开始

```java

暂时略过

```

## 项目架构
### 目录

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

```text
             User Application
                    |
                    v
             +-------------+
             |   Server    |
             +-------------+
                    |
          +---------+---------+
          |                   |
          v                   v
   +-------------+     +-------------+
   |  TeamOwner  |     |    Team     |
   +-------------+     +-------------+
          |                   |
          +---------+---------+
                    |
                    v
             +-------------+
             | Underlying  |
             |-------------|
             | Identity    |
             | Message     |
             | Thread      |
             | Socket      |
             +-------------+
                    |
                    v
             Network / Threads
```

