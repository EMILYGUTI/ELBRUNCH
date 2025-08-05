package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerteclado=new Scanner(System .in);
        System.out.println("listado de preguntas");


        System.out.println("1. algunas vez copiaste un codigo sin entender nada?");
        Boolean preguntauno=leerteclado.nextBoolean();
        System.out.println("2. has usado chatgpt para todas tus tareas?");
        Boolean preguntados=leerteclado.nextBoolean();
        System.out.println("3. cuantas veces has dicho mañana estudio eso?");
        String  preguntatres=leerteclado.nextLine();
        System.out.println("4. te has rendido al intentar programar?");
        Boolean preguntacuatro=leerteclado.nextBoolean();
        System.out.println("5. has querido golpear ah juan jose?");
        Boolean preguntacinco=leerteclado.nextBoolean();
        System.out.println("6. te han servido los 0.5 para algo?");
        Boolean preguntaseis=leerteclado.nextBoolean();
        System.out.println("7. has querido renunciar ah la juanfe?");
        Boolean preguntasiete=leerteclado.nextBoolean();
        System.out.println("8. le has copiado ah tu compañera?");
        Boolean preguntaocho=leerteclado.nextBoolean();
        System.out.println("9. te quedaste almozando los viernes y dijiste que no ibas ah clases?");
        Boolean preguntanueve=leerteclado.nextBoolean();
        System.out.println("10. te imaginas programando en el futuro?");
        Boolean preguntadiez=leerteclado.nextBoolean();

    }
}