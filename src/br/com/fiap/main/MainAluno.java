package br.com.fiap.main;

import br.com.fiap.bean.Aluno;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// RM 572956 Manuela de Lima Ramos
// RM 572258 Lena Haidar Halawi
// RM 569851 Lyvia Correa de Amorim

public class MainAluno {

    public static void main(String[] args) {

        Aluno manuela = new Aluno("Manuela de Lima Ramos",572956, LocalDate.parse("2008-02-02"));
        Aluno lyvia = new Aluno("Lyvia Correa de Amorim", 569851, LocalDate.parse("2007-07-25"));

        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate dataAtual = LocalDate.now();

        try {

            // aluno1
            aluno1.setNomeCompleto(JOptionPane.showInputDialog("Digite o nome do aluno: "));
            aluno1.setRegistroMatricula(Integer.parseInt(JOptionPane.showInputDialog("Digite a matrícula do aluno: ")));
            aluno1.setDataNascimento(LocalDate.parse(JOptionPane.showInputDialog("Digite a data de nascimento do aluno:\ndd/MM/yyyy "),dtf));

            // aluno2
            aluno2.setNomeCompleto(JOptionPane.showInputDialog("Digite o nome do aluno: "));
            aluno2.setRegistroMatricula(Integer.parseInt(JOptionPane.showInputDialog("Digite a matrícula do aluno: ")));
            aluno2.setDataNascimento(LocalDate.parse(JOptionPane.showInputDialog("Digite a data de nascimento do aluno: "),dtf));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro de digitação! Verifique se digitou corretamente.\nUse o formato dd/MM/yyyy para datas.");
        }

        String exibirMensagem = String.format(
                "ALUNO 1 --> Nome: %s\nNºMatrícula: %d\nIdade -> %s\n\n" +
                        "ALUNO 2 --> Nome: %s\nNºMatrícula: %d\nIdade ->%s\n\n" +
                        "ALUNO 3 --> Nome: %s\nNºMatrícula: %d\nIdade ->%s\n\n" +
                        "ALUNO 4 --> Nome: %s\nNºMatrícula: %d\nIdade ->%s\n\n",

                aluno1.getNomeCompleto(), aluno1.getRegistroMatricula(), aluno1.calcularIdadeCompleta(dataAtual),
                aluno2.getNomeCompleto(), aluno2.getRegistroMatricula(), aluno2.calcularIdadeCompleta(dataAtual),
                manuela.getNomeCompleto(), manuela.getRegistroMatricula(), manuela.calcularIdadeCompleta(dataAtual),
                lyvia.getNomeCompleto(), lyvia.getRegistroMatricula(), lyvia.calcularIdadeCompleta(dataAtual)
        );

        JOptionPane.showMessageDialog(null, exibirMensagem);
    }
}