package br.com.fiap.bean;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

// RM 572956 Manuela de Lima Ramos
// RM 572258 Lena Haidar Halawi
// RM 569851 Lyvia Correa de Amorim

public class Aluno {

    private int registroMatricula;
    private String nomeCompleto;
    private LocalDate dataNascimento;

    public Aluno() {
    }

    public Aluno(String nomeCompleto, int registroMatricula, LocalDate dataNascimento) {
        setNomeCompleto(nomeCompleto);
        setRegistroMatricula(registroMatricula);
        setDataNascimento(dataNascimento);
    }

    public String calcularIdadeCompleta(LocalDate dataAtual){
        Period tempo = Period.between(dataNascimento, dataAtual);
        return "\nAnos: " + tempo.getYears() + " anos\nMeses: " + tempo.getMonths() + " meses\nDias: " + tempo.getDays() + " dias";

    }

    public void setRegistroMatricula(int registroMatricula) {
        try {
            if (registroMatricula >= 80000 && registroMatricula <= 599999) {
                this.registroMatricula = registroMatricula;
            }else {
                throw new Exception("Número de matrícula inválido!");
            }
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public int getRegistroMatricula() {
        return registroMatricula;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        LocalDate dataMinima = LocalDate.parse("1960-01-01");
        try {
            if(dataNascimento.isAfter(dataMinima) && dataNascimento.isBefore(LocalDate.now())) {
                this.dataNascimento = dataNascimento;
            }else {
                throw new Exception("Formato inválido!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setNomeCompleto(String nomeCompleto) {
        try {
            this.nomeCompleto = nomeCompleto;
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, "Formato inválido");
        }
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }


}
