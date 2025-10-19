package br.com.fiap.javaclenarch;

public class Estudante {
    private String identificacaoInterna;
    private String nome;
    private String enderecoEmail;
    private int idade;

    private boolean idadeValida(int idade){
        if(idade >= 18){
            return true;
        }
        return false;
    }

    public Estudante(String identificacaoInterna, String nome, String enderecoEmail, int idade) throws IllegalAccessException {
        if(!idadeValida(idade)){
            throw new IllegalAccessException("Idade invalida");
        }

        this.identificacaoInterna = identificacaoInterna;
        this.nome = nome;
        this.enderecoEmail = enderecoEmail;
        this.idade = idade;
    }

    
}
