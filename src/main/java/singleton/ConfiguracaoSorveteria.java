package singleton;

public class ConfiguracaoSorveteria {

    private ConfiguracaoSorveteria() {};
    private static ConfiguracaoSorveteria instance = new ConfiguracaoSorveteria();
    public static ConfiguracaoSorveteria getInstance() {
        return instance;
    }

    private String nomeLoja;
    private String nomeGerente;

    public String getNomeLoja() {
        return nomeLoja;
    }

    public void setNomeLoja(String nomeLoja) {
        this.nomeLoja = nomeLoja;
    }

    public String getNomeGerente() {
        return nomeGerente;
    }

    public void setNomeGerente(String nomeGerente) {
        this.nomeGerente = nomeGerente;
    }
}
