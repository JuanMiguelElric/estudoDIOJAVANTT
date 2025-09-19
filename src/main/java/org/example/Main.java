package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            var scanner = new Scanner(System.in);
        System.out.println("informe o seu nome:");
        var name = scanner.next();
        System.out.println("Informe a sua idade");
        var age = scanner.nextInt();

        if (age >= 10){
            System.out.printf("%s você tem %s anos e pdoe dirigir", name, age);
        }else{
            System.out.printf("Você não pode dirigir");
        }

    }
}