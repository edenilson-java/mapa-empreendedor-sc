package sc.senai.mapaempreendedor.seed;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sc.senai.mapaempreendedor.domain.model.Empreendimento;
import sc.senai.mapaempreendedor.domain.model.Segmento;
import sc.senai.mapaempreendedor.domain.model.Status;
import sc.senai.mapaempreendedor.domain.repository.EmpreendimentoRepository;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * Componente responsável por popular o banco de dados
 * com empreendimentos fictícios na inicialização.
 *
 * Insere dados representativos de diferentes municípios,
 * segmentos e status de Santa Catarina.
 *
 * @author Edenilson Alves Gonçalves
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataSeeder.class);

    private final EmpreendimentoRepository repository;

    /**
     * Construtor com injeção de dependência.
     *
     * @param repository repositório de empreendimentos
     */
    public DataSeeder(EmpreendimentoRepository repository) {
        this.repository = repository;
    }

    /**
     * Executa o seed de dados na inicialização da aplicação.
     *
     * @param args argumentos de linha de comando
     */
    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            logger.info("Dados já existentes, seed ignorado.");
            return;
        }

        logger.info("Iniciando seed de dados...");

        List<Empreendimento> empreendimentos = Arrays.asList(
                criarEmpreendimento("Tech Solutions SC", "João Carlos Silva",
                        "Florianópolis", Segmento.TECNOLOGIA, "joao.silva@techsolutions.com.br",
                        Status.ATIVO, new BigDecimal("-27.5954"), new BigDecimal("-48.5480")),

                criarEmpreendimento("Comércio Verde Vale", "Maria Fernanda Oliveira",
                        "Joinville", Segmento.COMERCIO, "contato@comercioverde.com.br",
                        Status.ATIVO, new BigDecimal("-26.3045"), new BigDecimal("-48.8487")),

                criarEmpreendimento("Indústria Têxtil Blumenau", "Roberto Schneider",
                        "Blumenau", Segmento.INDUSTRIA, "(47) 3322-4455",
                        Status.ATIVO, new BigDecimal("-26.9194"), new BigDecimal("-49.0661")),

                criarEmpreendimento("AgroTech Oeste", "Ana Paula Bertoldi",
                        "Chapecó", Segmento.AGRONEGOCIO, "ana.bertoldi@agrotech.com.br",
                        Status.ATIVO, new BigDecimal("-27.0964"), new BigDecimal("-52.6158")),

                criarEmpreendimento("Serviços Digitais Sul", "Pedro Henrique Costa",
                        "Criciúma", Segmento.SERVICOS, "(48) 99912-3456",
                        Status.ATIVO, new BigDecimal("-28.6775"), new BigDecimal("-49.3697")),

                criarEmpreendimento("Porto Comércio Navegantes", "Luciana Santos",
                        "Itajaí", Segmento.COMERCIO, "luciana@portocomercio.com.br",
                        Status.ATIVO, new BigDecimal("-26.9081"), new BigDecimal("-48.6621")),

                criarEmpreendimento("Serra Catarinense Turismo", "Carlos Eduardo Ramos",
                        "Lages", Segmento.SERVICOS, "carlos@serraturismo.com.br",
                        Status.INATIVO, new BigDecimal("-27.8161"), new BigDecimal("-50.3261")),

                criarEmpreendimento("Balneário Digital", "Mariana Luz Ferreira",
                        "Balneário Camboriú", Segmento.TECNOLOGIA, "mariana@balneariodigital.com.br",
                        Status.ATIVO, new BigDecimal("-26.9906"), new BigDecimal("-48.6348")),

                criarEmpreendimento("Malhas Jaraguá", "Friedrich Weber",
                        "Jaraguá do Sul", Segmento.INDUSTRIA, "(47) 3275-8800",
                        Status.ATIVO, new BigDecimal("-26.4854"), new BigDecimal("-49.0713")),

                criarEmpreendimento("Consultoria Empresarial São José", "Tatiana Borges",
                        "São José", Segmento.SERVICOS, "tatiana@consultoriasj.com.br",
                        Status.ATIVO, new BigDecimal("-27.6136"), new BigDecimal("-48.6366")),

                criarEmpreendimento("Orgânicos da Ilha", "Rafael Nascimento",
                        "Florianópolis", Segmento.AGRONEGOCIO, "rafael@organicosilha.com.br",
                        Status.ATIVO, null, null),

                criarEmpreendimento("Metal Sul Indústria", "Gustavo Pereira Lima",
                        "Criciúma", Segmento.INDUSTRIA, "gustavo@metalsul.ind.br",
                        Status.INATIVO, null, null),

                criarEmpreendimento("StartUp Hub Floripa", "Camila Rodrigues",
                        "Florianópolis", Segmento.TECNOLOGIA, "camila@startuphub.io",
                        Status.ATIVO, new BigDecimal("-27.5935"), new BigDecimal("-48.5585")),

                criarEmpreendimento("Sabores do Vale Europeu", "Helena Schmidt",
                        "Brusque", Segmento.COMERCIO, "(47) 3351-7700",
                        Status.ATIVO, null, null),

                criarEmpreendimento("Palhoça Tech Park", "Diego Almeida Souza",
                        "Palhoça", Segmento.TECNOLOGIA, "diego@palhotechpark.com.br",
                        Status.ATIVO, new BigDecimal("-27.6453"), new BigDecimal("-48.6679"))
        );

        repository.saveAll(empreendimentos);
        logger.info("Seed concluído: {} empreendimentos cadastrados.", empreendimentos.size());
    }

    /**
     * Cria uma instância de Empreendimento com os dados fornecidos.
     *
     * @param nome nome do empreendimento
     * @param responsavel nome do responsável
     * @param municipio município de SC
     * @param segmento segmento de atuação
     * @param contato informação de contato
     * @param status status do empreendimento
     * @param latitude latitude geográfica ou null
     * @param longitude longitude geográfica ou null
     * @return instância de Empreendimento pronta para persistência
     */
    private Empreendimento criarEmpreendimento(String nome, String responsavel,
                                                String municipio, Segmento segmento,
                                                String contato, Status status,
                                                BigDecimal latitude, BigDecimal longitude) {
        Empreendimento e = new Empreendimento();
        e.setNomeEmpreendimento(nome);
        e.setNomeEmpreendedorResponsavel(responsavel);
        e.setMunicipio(municipio);
        e.setSegmento(segmento);
        e.setContato(contato);
        e.setStatus(status);
        e.setLatitude(latitude);
        e.setLongitude(longitude);
        return e;
    }
}
