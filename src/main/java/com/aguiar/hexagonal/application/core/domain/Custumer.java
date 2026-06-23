package com.aguiar.hexagonal.application.core.domain;

public class Custumer {

    public Custumer(){
        this.isValidCpf = false;
    }

    public Custumer(String id, String name, Addrees addrees, String cpf, Boolean isValidCpf) {
        this.id = id;
        this.name = name;
        this.addrees = addrees;
        this.cpf = cpf;
        this.isValidCpf = isValidCpf;
    }

    private String id;

    private String name;

    private Addrees addrees;

    private String cpf;

    private Boolean isValidCpf;

}
