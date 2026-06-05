package com.consumption.crud.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Alunos")
public class AlunoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String nomeALuno;
    private String sobreNomeAluno;
    private String emailALuno;
    private String cpfAluno;
    private String rgALuno;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomeALuno() {
        return nomeALuno;
    }

    public void setNomeALuno(String nomeALuno) {
        this.nomeALuno = nomeALuno;
    }

    public String getSobreNomeAluno() {
        return sobreNomeAluno;
    }

    public void setSobreNomeAluno(String sobreNomeAluno) {
        this.sobreNomeAluno = sobreNomeAluno;
    }

    public String getEmailALuno() {
        return emailALuno;
    }

    public void setEmailALuno(String emailALuno) {
        this.emailALuno = emailALuno;
    }

    public String getCpfAluno() {
        return cpfAluno;
    }

    public void setCpfAluno(String cpfAluno) {
        this.cpfAluno = cpfAluno;
    }

    public String getRgALuno() {
        return rgALuno;
    }

    public void setRgALuno(String rgALuno) {
        this.rgALuno = rgALuno;
    }
}
