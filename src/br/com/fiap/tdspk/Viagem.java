package br.com.fiap.tdspk;

public class Viagem {
    private Cliente cliente;
    private Motorista motorista;
    private String origem;
    private String destino;
    private String formaDePagamento;
    private double valor;
    //No main vai setar qual é a origem/destino, a forma de pagamento e gerar o valor
    public Viagem(Cliente cliente, Motorista motorista, String origem, String destino, String formaDePagamento, double valor) {
        this.cliente = cliente;
        this.motorista = motorista;
        this.origem = origem;
        this.destino = destino;
        this.formaDePagamento = formaDePagamento;
        this.valor = valor;
    }

    public void mostrarDados() {
        System.out.println("\n -=-=- Dados da Viagem -=-=- ");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Telefone: " + cliente.getTelefone());
        System.out.println("Origem: " + origem);
        System.out.println("Destino: " + destino);
        System.out.println("Valor: " + valor);
        System.out.println("Forma de pagamento: " + formaDePagamento);

        System.out.println("\n -=-=- Dados do Motorista -=-=- ");
        motorista.mostrarDados();
    }
}