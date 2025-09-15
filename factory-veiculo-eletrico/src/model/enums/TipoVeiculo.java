package model.enums;

public enum TipoVeiculo {
    CARRO("carro"),
    MOTO("moto"),
    PATINETE("patinete");

    private final String nome;

    TipoVeiculo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}