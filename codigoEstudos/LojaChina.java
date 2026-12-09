package codigoEstudos;

import java.util.Locale;

public class LojaChina {

    private String codigo;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidadeEstoque;

    public LojaChina(String codigo, String nome, String categoria, double preco, int quantidadeEstoque) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do produto é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("A categoria do produto é obrigatória.");
        }
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("O preço deve ser um número válido e não negativo.");
        }
        if (quantidadeEstoque < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }

        this.codigo = codigo.trim();
        this.nome = nome.trim();
        this.categoria = categoria.trim();
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public boolean estaDisponivel() {
        return quantidadeEstoque > 0;
    }

    // Regra demonstrativa: produtos acima de R$ 100 podem receber desconto.
    public boolean desconto() {
        return preco > 100;
    }

    public boolean adicionarEstoque(int quantidade) {
        if (quantidade <= 0 || quantidade > Integer.MAX_VALUE - quantidadeEstoque) {
            return false;
        }

        quantidadeEstoque += quantidade;
        return true;
    }

    public boolean retirarEstoque(int quantidade) {
        if (quantidade <= 0 || quantidade > quantidadeEstoque) {
            return false;
        }

        quantidadeEstoque -= quantidade;
        return true;
    }

    public void status() {
        String precoFormatado = String.format(Locale.forLanguageTag("pt-BR"), "%.2f", preco);

        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: R$ " + precoFormatado);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        System.out.println("Disponível: " + (estaDisponivel() ? "Sim" : "Não"));
        System.out.println("Pode receber desconto? " + (desconto() ? "Sim" : "Não"));
    }
}
