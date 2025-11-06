package SegundaQuestao;

import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos Veiculos voce quer inserir:");
        int qtd = sc.nextInt();

        sc.nextLine();

        Veiculo[] veiculos = new Veiculo[qtd];

        for (int i = 0; i < veiculos.length; i++){
            int opcao;
            System.out.println("1 - Carro || 2 - Moto || 3 - Van");
            opcao = sc.nextInt();

            System.out.println("Veiculo é metalico?");
            boolean ehMetalica = sc.nextBoolean();

            System.out.println("Insira o valor de fabricação:");
            float vlrFabricacao = sc.nextFloat();

            System.out.println("Insira a quantidade disponivel:");
            int qtdDisp = sc.nextInt();

            if(opcao == 1){
                System.out.println("Numero de portas do carro:");
                int numPortas = sc.nextInt();

                System.out.println("Carro é automático?");
                boolean ehAutomatico = sc.nextBoolean();

                veiculos[i] = new Carro(ehMetalica,vlrFabricacao,qtdDisp,numPortas,ehAutomatico);
            }else if(opcao == 2){
                System.out.println("Qual a cilindrada da moto:");
                int qtdCilindradas = sc.nextInt();

                veiculos[i] = new Moto(ehMetalica,vlrFabricacao,qtdDisp,qtdCilindradas);
            } else if (opcao == 3){
                System.out.println("Quantidade de assentos da van:");
                int qtdAssentos = sc.nextInt();
                System.out.println("Peso máximo que a van suporta:");
                float pesoSuportado = sc.nextFloat();

                veiculos[i] = new Van(ehMetalica,vlrFabricacao,qtdDisp,qtdAssentos,pesoSuportado);
            }

        }
        System.out.println("------ Veiculos Cadastrados ------");
        for (int i = 0; i <veiculos.length ; i++) {
            System.out.printf("%dº veiculo:%n",i +1);
            veiculos[i].mostrarInfo();

        }

    }
}
