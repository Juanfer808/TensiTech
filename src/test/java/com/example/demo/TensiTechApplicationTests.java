package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(useMainMethod = SpringBootTest.UseMainMethod.ALWAYS)
class TensiTechApplicationTests {

    @Test
    @DisplayName("Carga el contexto de la aplicación (Smoke Test)")
    void contextLoads() {
        
    }
    
}