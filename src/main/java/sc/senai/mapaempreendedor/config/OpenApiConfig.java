package sc.senai.mapaempreendedor.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do SpringDoc OpenAPI para documentação Swagger.
 *
 * Define metadados da API como título, descrição, versão e contato.
 *
 * @author Edenilson Alves Gonçalves
 */
@Configuration
public class OpenApiConfig {

    /**
     * Configura o objeto OpenAPI com informações da aplicação.
     *
     * @return instância configurada do OpenAPI
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Mapa Empreendedor SC — API")
                        .description("API REST para cadastro, consulta e gestão de empreendimentos " +
                                "no estado de Santa Catarina. Inclui CRUD completo, busca com filtros, " +
                                "estatísticas e integração com mapa interativo.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Edenilson Alves Gonçalves")
                                .email("edenilson@email.com")));
    }
}
