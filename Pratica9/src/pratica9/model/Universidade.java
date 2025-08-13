package pratica9.model;

public class Universidade {
    private String nome;
    private Professor[] professor;
    private String endereco;
    private int nsala;
    private int quantProf;

    public Universidade(String nome, Professor professor, String endereco, int nsala) {
        this.nome = nome;
        this.professor = new Professor[4];
        this.endereco = endereco;
        this.nsala = nsala;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Professor[] getProfessor() {
        Professor[] resultado = new Professor[quantProf];
        for (int i = 0; i < quantProf; i++) {
            resultado[i] = professor[i];
        }
        return resultado;
    }

    public void setProfessor(Professor[] professor) {
        this.professor = professor;
    }

    public int getQuantProf() {
        return quantProf;
    }
    
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getNsala() {
        return nsala;
    }

    public void setNsala(int nsala) {
        this.nsala = nsala;
    }
    
    public void addProf(Professor prof) {
            professor[quantProf] = prof ;
            quantProf++;
    }

    public boolean removProf(String nome) {
        for (int i = 0; i < quantProf; i++) {
            if (professor[i].getNome() == (nome)) {
                for (int j = i; j < quantProf - 1; j++) {
                    professor[j] = professor[j + 1];
                }
                professor[quantProf - 1] = null;
                quantProf--;
                return true;
            }
        }
        return false;

    }
@Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Universidade ");
        sb.append("  Nome: ").append(nome);
        sb.append("  Endereço: ").append(endereco);
        sb.append("  Número da Sala: ").append(nsala);
        sb.append("  Professores: ");
        for (int i = 0; i < quantProf; i++) {
            sb.append("    ").append(professor[i]);
        }
        sb.append("}");
        return sb.toString();

    } 
}
