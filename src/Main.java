void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("""
    **************************************
    Dados iniciais do cliente:
    
    Nome:             Alan Ferreira
    Tipo conta:       Corrente
    Saldo inicial:    R$ 10000,00
    **************************************
    """);

    int op = 0;

    while(op != 4){
        System.out.println("Operacoes");
        System.out.println("""
        1 - Consultar saldo
        2 - Receber valor
        3 - Transferir valor
        4 - Sair
        """);
        System.out.println("Digite a opcao desejada:");
        op = sc.nextInt();
    }

}
