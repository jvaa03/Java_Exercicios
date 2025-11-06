package primeiraQuestao;

import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a quantidade de ingressos:");
        int qtd = input.nextInt();
        input.nextLine();

        Ingresso[] ingressos = new Ingresso[qtd];

        for (int i = 0; i < ingressos.length ; i++) {

            System.out.println(" 1 - Ingresso Comum ---- 2 - Ingresso Vip");
            int opcao = input.nextInt();
            input.nextLine();

            System.out.println("Digite o nome do evento:");
            String nomeEvento = input.nextLine();

            System.out.println("Seu Ingresso é meia?");
            boolean ehMeia = input.nextBoolean();

            System.out.println("Digite o preço do ingresso:");
            float preco = input.nextFloat();

            System.out.println("Digite o lote do ingresso:");
            int lote = input.nextInt();

            if(opcao == 1){
                ingressos[i] = new IngressoComum(nomeEvento,ehMeia,preco,lote);
            }else{
                ingressos[i] = new IngressoVip(nomeEvento,ehMeia,preco,lote);
            }




        }


        System.out.println("------ Ingressos Cadastrados ------");
        for (int i = 0; i < ingressos.length; i++){
            System.out.printf("Ingresso %d:\n",i + 1);
            ingressos[i].mostrarInfo();

        }
        input.close();

    }
}
