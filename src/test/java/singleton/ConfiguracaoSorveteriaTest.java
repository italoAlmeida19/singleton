package singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConfiguracaoSorveteriaTest {

    @Test
    public void deveRetornarNomeLoja() {
        ConfiguracaoSorveteria.getInstance().setNomeLoja("Sorveteria Gelada");
        assertEquals("Sorveteria Gelada", ConfiguracaoSorveteria.getInstance().getNomeLoja());
    }

    @Test
    public void deveRetornarNomeGerente() {
        ConfiguracaoSorveteria.getInstance().setNomeGerente("Sr. Silva");
        assertEquals("Sr. Silva", ConfiguracaoSorveteria.getInstance().getNomeGerente());
    }
}