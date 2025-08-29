package br.com.etechas.models;

import br.com.etechas.enums.TipoEnum;

public class Conta {
    private double saldo;
    private String tipo;

    public Conta(double valorInicial){
        this.saldo = valorInicial;
        this.tipo = "Corrente"
    }

    public Conta(double valorInicial, String tipo){
        this.saldo = valorInicial;
        this.tipo = tipo;
    }
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    //retorno
    //método escolha (true and false)
    public boolean depositar(double valor){
        if (valor <= 1000 && tipo.equalsIgnoreCase("Poupança")){
            this.saldo += valor;
        return true;
        }
        else
            return false;
    }

    public boolean sacar (double valor){
        if (valor < saldo)
            return true;
        else
            return false;
    }

    public boolean transferir(double valor, Conta contaDestino){
        if (valor > saldo && contaDestino.tipo.equals("Corrente"))
            return true;
        else
            return false;
    }

}
