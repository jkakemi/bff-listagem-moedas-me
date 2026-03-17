package br.com.moedas.domain.model;

public class Moedas {
    private String codigoBacen;
    private String sigla;
    private String descricao;

    public Moedas(String codigoBacen, String sigla, String descricao) {
        this.codigoBacen = codigoBacen;
        this.sigla = sigla;
        this.descricao = descricao;
    }

    public String getCodigoBacen() {
        return codigoBacen;
    }
    public String getSigla() {
        return sigla;
    }
    public String getDescricao() {
        return descricao;
    }
}
