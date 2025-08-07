import java.util.Scanner;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Exercicio 1
        Scanner sc=new Scanner(System.in);
        System.out.println("Digite a senha: ");
        int senha =sc.nextInt();

        while(senha!=123){
            System.out.println("Digite a senha novamente: ");
            senha = sc.nextInt();
        } if (senha == 123){
            System.out.println("Acesso Permitido");
        }

        //Exercicio 2
        int contador = 1;

            System.out.println("Contador: " + contador);
            contador++;

        //Exercicio 3
        Scanner sc1=new Scanner(System.in);

        int numeroSecreto = new Random().nextInt(100) + 1;
        int tentativas = 0;
        int palpites = 0;

        System.out.println("Jogo da Advinhacao");
        System.out.println("Tente advinhar o numero de 1 a 100");

        while (palpites != numeroSecreto) {
            System.out.println("Digite seu palpite: ");
            palpites = sc.nextInt();
            tentativas++;

            if (palpites < numeroSecreto) {
                System.out.println("Muito baixo");
        } else if (palpites > numeroSecreto) {
                System.out.println("Muito alto");
            } else {
                System.out.println("Parabens! Voce acertou em " +  tentativas + " tentativas");
            }

        }

        //Exercicio 4
        Scanner sc2=new Scanner(System.in);
        double saldo = 2000.0;
        double saque = 1;

        System.out.println("CAIXA ELETRONICO");
        System.out.println("Seu saldo inicial e de: " + saldo);

        while (saque > 0) {
            System.out.println("Digite o valor para o saque (0 ou negativo para sair) R$: ");
            saque = sc2.nextDouble();

            if (saque > 0 && saque <= saldo) {
            saldo -= saque;
            System.out.println("Seu saque foi realizado!" + saque);
            System.out.println("Novo saldo: " + saldo);
            } else if (saque > saldo) {
                System.out.println("Saldo insuficiente! tente outro valor");
            }
        }

        System.out.println("Obrigado por utilizar nosso caixa!");

        //Exercicios do-while
        //Exercicio 1
        Scanner sc3=new Scanner(System.in);
        String opcao;
        do {
            System.out.println("Executando o processo...");
            System.out.println("Deseja executar novamente?");
            opcao = sc3.nextLine();

        // Enquanto a opção é IGUAL a s OU S repita
        } while(opcao.equals("s") || opcao.equals("S"));

        System.out.println("Processo encerrado!");

        //Exercicio 2
        Scanner sc4=new Scanner(System.in);
        int num;
        int soma = 0;

        System.out.println("Somador de numeros");
        System.out.println("Digite numeros para somar. Digite 0 para sair");

        do {
            System.out.println("Digite um numero: ");
            num = sc4.nextInt();
            soma += num;
        } while  (num != 0);
        System.out.println("Soma total: " + soma);

        //Exercicio 3
        Scanner sc5 = new Scanner(System.in);
        String senha2;

        System.out.println("Validacao de senha");

        do {
            System.out.println("Crie sua senha com pelo menos 8 caracteres: ");
            senha2 = sc5.nextLine();

            if (senha2.length() < 8) {
                System.out.println("Senha invalida, precisa de 8 caracteres");

            }
        } while (senha2.length() < 8);

        System.out.println("Senha valida!");

        //Exercicio 4
        Scanner sc6 = new Scanner(System.in);
        int opcao2;

        do {
            System.out.println("Calculadora interativa");
            System.out.println("1- Adicao");
            System.out.println("2- Subtracao");
            System.out.println("3- Multiplicacao");
            System.out.println("4- Divisao");
            System.out.println("5- Sair");
            System.out.println("Escolha uma opcao: ");
            opcao2 = sc6.nextInt();

            if (opcao2 == 1) {

            }
        }

        //EXERCICIOS FOR
        //EXERCICIO 1

        for (int i = 1; i <= 10; i++) {
            System.out.println("Contagem: " + i);
        }
        System.out.println("Tempo!");

        //Exercicio 2
        Scanner sc7 = new Scanner(System.in);
        System.out.println("Insira um numero: ");
        int numero = sc7.nextInt();

        System.out.println("Tabuada de " +  numero + ":");

        for (int i = 1; i <=10 ; i++) {
            int resultado = numero * i;
            System.out.println("Resultado: " + resultado);
        }

        //Exercicio 3
        Scanner sc8 = new Scanner(System.in);

        System.out.println("Informe um numero!");
        int num2 = sc.nextInt();
        int resultado = 1;

        for (int i = num2; i > 1; i--) {
            resultado *= i;
        }
        System.out.println(resultado);

        //Exercicio 4
        // Comeco pelo 2 ate 100
        for (int i = 2; i <= 100 ; i++) {
            boolean primo = true;

            // Laço interno - verifica se existe uma divisão possível
            for (int j = 2; j < i; j++) {
                // Se existe uma divisao possivel primo vira false e saio do
                // for com o break
                if (i % j == 0)
                {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(i + " é primo!");
            }
        }


    }


    }
