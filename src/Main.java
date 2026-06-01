void main() {
    Scanner sc = new Scanner(System.in);

    String nome = "Alan Ferreira";
    String tipoConta = "Corrente";
    double saldo = 10000;

    System.out.printf("""
            **************************************
            Dados iniciais do cliente:
            
            Nome:             %s
            Tipo conta:       %s
            Saldo inicial:    R$ %.2f
            **************************************
            """, nome, tipoConta, saldo);

    int op = 0;

    while(op != 4){
        System.out.println("\nOperacoes");
        System.out.println("""
        1 - Consultar saldo
        2 - Receber valor
        3 - Transferir valor
        4 - Sair
        """);
        System.out.println("Digite a opcao desejada:");
        op = sc.nextInt();
        if(op <= 0 || op >= 5){
            System.out.println("Opcao invalida");
        }

        if(op == 1){
            System.out.printf("O saldo atual é R$ %.2f\n", saldo);
        } else if (op == 2) {
            System.out.println("Informe o valor a receber:");
            saldo += sc.nextDouble();
            System.out.printf("Saldo atualizado: R$ %.2f\n", saldo);
        } else if (op == 3) {
            System.out.println("Informe o valor que deseja transferir:");
            double transferir = sc.nextDouble();
            if (transferir > saldo){
                System.out.println("Nao ha saldo suficiente para fazer essa transferencia!\n");
            }
            else {
                saldo -= transferir;
                System.out.printf("Saldo atualizado: R$ %.2f\n", saldo);
            }
    }

    }

}
