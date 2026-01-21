package com.slotexercise.slotexercise.infrastructure.configuration;

import com.slotexercise.slotexercise.application.service.SlotService;
import com.slotexercise.slotexercise.application.usecase.CreateSlotUseCase;
import com.slotexercise.slotexercise.domain.port.out.SlotRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SlotConfig {

    @Bean
    public CreateSlotUseCase createSlotUseCase(SlotRepositoryPort slotRepositoryPort){
        return new SlotService(slotRepositoryPort);
    }
}
