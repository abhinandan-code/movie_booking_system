package com.booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.script.DefaultRedisScript;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: LuaConfig
 */
@Configuration
public class LuaConfig {

    @Bean
    public DefaultRedisScript<Long> lockSeatsScript() {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("lock_seats.lua"));
        script.setResultType(Long.class);
        return script;
    }
}
