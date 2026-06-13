package com.md.basePlatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.mybatis.spring.annotation.MapperScan;

/**
 * 这是项目的启动类（程序入口类）。
 *
 * 一个标准的 Spring Boot 项目，通常都会有一个这样的类：
 * 用于告诉框架从哪里启动、扫描哪些组件、加载哪些自动配置。
 */
@SpringBootApplication
// 扫描 MyBatis 的 Mapper 接口所在包，让这些接口可以被 Spring 容器识别并注入。
@MapperScan("com.md.basePlatform.mapper")
// 开启配置属性绑定功能，把配置文件中的参数绑定到 Java 对象。
@EnableConfigurationProperties
public class BasePlatformApplication {

	/**
	 * 主入口方法，JVM 会从这里开始执行程序。
	 *
	 * @param args 启动参数（命令行传入的参数）
	 */
	public static void main(String[] args) {
		// 启动 Spring Boot 应用后会依次完成：
		// 1) 创建 Spring 容器（应用上下文）
		// 2) 执行自动配置
		// 3) 扫描并注册 Bean
		// 4) 启动内嵌 Web 服务器（例如 Tomcat，前提是项目引入了 Web 依赖）
		SpringApplication.run(BasePlatformApplication.class, args);
	}

}
