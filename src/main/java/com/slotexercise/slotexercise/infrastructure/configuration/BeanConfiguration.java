package com.slotexercise.slotexercise.infrastructure.configuration;

import com.slotexercise.slotexercise.application.service.ReserveService;
import com.slotexercise.slotexercise.application.service.SlotService;
import com.slotexercise.slotexercise.application.service.UserService;
import com.slotexercise.slotexercise.domain.port.out.ReserveRepositoryPort;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;
import com.slotexercise.slotexercise.domain.port.out.UserRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public SlotService slotService(SlotRepositoryPort slotRepositoryPort){
        return new SlotService(slotRepositoryPort);
    }

    @Bean
    public UserService userService(UserRepositoryPort userRepositoryPort){
        return new UserService(userRepositoryPort);
    }

    @Bean
    public ReserveService reserveService(
            ReserveRepositoryPort reserveRepositoryPort,
            UserRepositoryPort userRepositoryPort,
            SlotRepositoryPort slotRepositoryPort
    ){
        return new ReserveService(reserveRepositoryPort, userRepositoryPort, slotRepositoryPort);
    }
}
