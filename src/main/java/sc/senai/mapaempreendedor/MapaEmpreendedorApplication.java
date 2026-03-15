package sc.senai.mapaempreendedor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Mapa Empreendedor SC.
 *
 * Ponto de entrada do Spring Boot que inicializa todos os
 * componentes, configurações e o servidor embutido.
 *
 * @author Edenilson Alves Gonçalves
 */
@SpringBootApplication
public class MapaEmpreendedorApplication {

    /**
     * Método principal que inicia a aplicação Spring Boot.
     *
     * @param args argumentos de linha de comando
     */
    public static void main(String[] args) {
        SpringApplication.run(MapaEmpreendedorApplication.class, args);
    }
}
