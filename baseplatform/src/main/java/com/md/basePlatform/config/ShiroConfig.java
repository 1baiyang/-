package com.md.basePlatform.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.realm.text.IniRealm;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 最小化 Shiro 配置类。
 * 这是一个SpringBoot 集成 Shiro 安全框架的最小化配置，只集成、不拦截，让项目所有接口完全开放、无需登录、无需权限即可访问。
 */
@Configuration
public class ShiroConfig {

    /**
     * 启动阶段使用的内存 Realm。
     *
     * @return Realm Bean
     */
    @Bean
    public IniRealm iniRealm() {
        return new IniRealm("classpath:shiro-users.ini");
    }

    /**
     * 安全管理器 Bean。
     *
     * @param iniRealm Realm 实例
     * @return 安全管理器
     */
    @Bean
    public SecurityManager securityManager(IniRealm iniRealm) {
        DefaultWebSecurityManager manager = new DefaultWebSecurityManager();
        manager.setRealm(iniRealm);
        return manager;
    }

    /**
     * Shiro 过滤器 Bean。
     *
     * @param securityManager 安全管理器
     * @return 过滤器 Bean
     */
    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean(SecurityManager securityManager) {
        ShiroFilterFactoryBean bean = new ShiroFilterFactoryBean();
        bean.setSecurityManager(securityManager);
        Map<String, String> chain = new LinkedHashMap<String, String>();
        chain.put("/drones/page", "anon");
        chain.put("/error", "anon");
        chain.put("/**", "anon");
        bean.setFilterChainDefinitionMap(chain);
        return bean;
    }
}
