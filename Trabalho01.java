package model;

public class Trabalho {

    private int idAluno;
    private String nomeArquivo;
    private int numeroPaginas;

    public Trabalho(int idAluno, String nomeArquivo, int numeroPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numeroPaginas = numeroPaginas;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String toString() {
        return "Aluno: " + idAluno + " | Arquivo: " + nomeArquivo + " | Paginas: " + numeroPaginas;
    }
}