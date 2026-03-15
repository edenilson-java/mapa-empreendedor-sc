package sc.senai.mapaempreendedor.service.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Validator Bean Validation para municípios de Santa Catarina.
 *
 * Realiza comparação normalizada (trim, sem acentos e case-insensitive)
 * com base em uma lista oficial de municípios do estado.
 *
 * @author Edenilson Alves Gonçalves
 */
public class MunicipioSantaCatarinaValidator implements ConstraintValidator<MunicipioSantaCatarina, String> {

    private static final String RESOURCE_PATH = "municipios-sc.txt";
    private static final Set<String> MUNICIPIOS_SC = carregarMunicipios();

    /**
     * Valida se o município informado pertence ao estado de Santa Catarina.
     *
     * @param value valor do campo município
     * @param context contexto da validação
     * @return true quando o valor é válido para o estado
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }

        return MUNICIPIOS_SC.contains(normalizar(value));
    }

    /**
     * Normaliza texto para comparação consistente.
     *
     * @param valor texto de entrada
     * @return texto normalizado sem acentos e em minúsculas
     */
    private static String normalizar(String valor) {
        String trim = valor.trim();
        String semAcentos = Normalizer.normalize(trim, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "");
        return semAcentos.toLowerCase();
    }

    /**
     * Carrega a lista de municípios de SC a partir dos recursos da aplicação.
     *
     * @return conjunto de municípios normalizados
     */
    private static Set<String> carregarMunicipios() {
        InputStream inputStream = MunicipioSantaCatarinaValidator.class
                .getClassLoader()
                .getResourceAsStream(RESOURCE_PATH);

        if (inputStream == null) {
            throw new IllegalStateException("Recurso de municípios não encontrado: " + RESOURCE_PATH);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .map(String::trim)
                    .filter(linha -> !linha.isBlank())
                    .collect(Collectors.toUnmodifiableSet());
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao carregar municípios de Santa Catarina", e);
        }
    }
}
