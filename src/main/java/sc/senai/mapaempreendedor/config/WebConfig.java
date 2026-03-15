package sc.senai.mapaempreendedor.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuração web da aplicação.
 *
 * Define regras de CORS para permitir requisições
 * da interface web servida pelo próprio Spring.
 *
 * @author Edenilson Alves Gonçalves
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configura CORS para permitir acesso da interface web.
     *
     * @param registry registro de mapeamentos CORS
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
