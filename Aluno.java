class Aluno {
    private String nome;
    private int matricula;
    private Boletim boletim; // COMPOSIÇÃO: Boletim é criado junto com o Aluno
    
    public Aluno(String nome, int matricula, double notaMat, double notaPort) {
        this.nome = nome;
        this.matricula = matricula;
        this.boletim = new Boletim(notaMat, notaPort); // Boletim nasce com o Aluno
    }
    
    public String getNome() {
        return nome;
    }
    
    public void exibirDados() {
        System.out.println("Aluno: " + nome + " (Matrícula: " + matricula + ")");
        boletim.exibirBoletim();
    }
}