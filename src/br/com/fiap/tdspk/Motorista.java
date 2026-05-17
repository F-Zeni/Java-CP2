package br.com.fiap.tdspk;

public class Motorista {
    private String nome;
    private Veiculo veiculo;

    public Motorista(String nome, String cnh, Veiculo veiculo) {
        this.nome = nome;
        this.veiculo = veiculo;
    }

    public String getNome() {
        return nome;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void mostrarDados() {
        System.out.println("Motorista: " + nome);
        System.out.println("Modelo do carro: " + veiculo.getModelo());
        System.out.println("Placa do carro: " + veiculo.getPlaca());
        System.out.println("Cor do carro: " + veiculo.getCor());
    }

}