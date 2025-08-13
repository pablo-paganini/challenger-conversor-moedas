package moedas.conversor.challenger.principais;

import moedas.conversor.challenger.classes.ConversorMoedas;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("""
                    ***********************************************************************
                     ======$=$=====SEJA BEM-VINDO(A) AO CONVERSOR DE MOEDAS=======$=$=====
                    
                        1.DÓLAR >>>> PESO ARGENTINO         2.PESO ARGENTINO  >>>> DÓLAR
                    
                        3.DÓLAR >>>> REAL BRASILEIRO        4.REAL BRASILEIRO >>>> DÓLAR
                    
                        5.DÓLAR >>>> PESO COLOMBIANO        6.PESO COLOMBIANO >>>> DÓLAR
                    
                        7.SAIR DO CONVERSOR DE MOEDAS
                    ***********************************************************************
                    """);
            System.out.print("Escolha a opção que deseja: ");
            int opcaoEscolhida = scanner.nextInt();
            if(opcaoEscolhida >= 1 && opcaoEscolhida <= 6) {
                System.out.print("Digite o valor que deseja converter: ");
                double valor = scanner.nextDouble();
                try {
                    ConversorMoedas conversor = new ConversorMoedas();
                    System.out.printf("\nO VALOR %.2f %s\n", valor, conversor.converte(opcaoEscolhida, valor));
                }catch(Exception exception) {
                    throw new RuntimeException("Ocorreu um erro!");
                }
            }
            else if(opcaoEscolhida == 7) {
                System.out.println("Saindo...");
                break;
            }
            else{
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }
}
