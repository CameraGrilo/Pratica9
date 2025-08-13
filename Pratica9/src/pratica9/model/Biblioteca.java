package pratica9.model;

public class Biblioteca {
    private String nome;
    private Livro[] livros;
    private int numeroEs;
    private int quantLiv;

    public Biblioteca(String nome, int numeroEs) {
        this.nome = nome;
        this.numeroEs = numeroEs;
        this.livros = new Livro[2]; 
        this.quantLiv = 0;
    }

    public void addLivro(Livro livro) {
        if (quantLiv < livros.length) {
            livros[quantLiv] = livro;
            quantLiv++;
        } else {
            System.out.println("A biblioteca está cheia");
        }
    }

    public boolean removerLivro(String nome) {
        for (int i = 0; i < quantLiv; i++) {
            if (livros[i].getNome() == (nome)) {
                for (int j = i; j < quantLiv - 1; j++) {
                    livros[j] = livros[j + 1];
                }
                livros[quantLiv - 1] = null;
                quantLiv--;
                return true;
            }
        }
        return false;
    }

    public Livro[] getLivros() {
        Livro[] resultado = new Livro[quantLiv];
        for (int i = 0; i < quantLiv; i++) {
            resultado[i] = livros[i];
        }
        return resultado;
    }

    public void setLivros(Livro[] livros) {
        this.livros = livros;
    }

    public int getQuantLiv() {
        return quantLiv;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumeroEs() {
        return numeroEs;
    }

    public void setNumeroEs(int numeroEs) {
        this.numeroEs = numeroEs;
    }

    @Override
    public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Biblioteca{");
    sb.append("nome=").append(nome);
    sb.append(", numeroEs=").append(numeroEs);
    sb.append(", quantLiv=").append(quantLiv);
    sb.append(", livros=[");
    for (int i = 0; i < quantLiv; i++) {
        sb.append(livros[i]);
    }
    return sb.toString();
}
    
    
}
