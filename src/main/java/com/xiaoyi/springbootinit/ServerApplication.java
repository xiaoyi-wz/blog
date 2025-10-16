package com.xiaoyi.springbootinit;

import cn.hutool.core.util.StrUtil;
import com.xiaoyi.springbootinit.utils.CommonUtils;
import com.xiaoyi.springbootinit.utils.StrPool;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 主类（项目启动入口）
 *
 * @author <a href="https://github.com/xiaoyi-wz">xiaoyi</a>
 */
// todo 如需开启 Redis，须移除 exclude 中的内容
@SpringBootApplication(exclude = {RedisAutoConfiguration.class})
@MapperScan("com.xiaoyi.springbootinit.mapper")
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@Slf4j
public class ServerApplication {

    public static void main(String[] args) {

        SpringApplication springApplication = new SpringApplication(ServerApplication.class);
        ConfigurableApplicationContext application = springApplication.run(args);
        Environment env = application.getEnvironment();
        log.info("\n----------------------------------------------------------\n\t" +
                        "应用 '{}' 启动成功! 访问连接：\n\t" +
                        "在线接口文档：http://{}:{}/doc.html\n" +
                        "----------------------------------------------------------",
                env.getProperty("spring.application.name"),
                CommonUtils.getLocalIpAddress(),
                env.getProperty("server.port") + (StrUtil.isNotEmpty(env.getProperty("server.servlet.context-path"))
                        ? env.getProperty("server.servlet.context-path") : StrPool.SYMBOL_EMPTY)
        );
    }

}
