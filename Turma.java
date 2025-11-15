class Turma {
    private String codigo;
    private Aluno[] alunos; // AGREGAÇÃO: Alunos existem independentemente
    private int quantidade;
    
    public Turma(String codigo, int capacidade) {
        this.codigo = codigo;
        this.alunos = new Aluno[capacidade];
        this.quantidade = 0;
    }
    
    public void adicionarAluno(Aluno aluno) {
        if (quantidade < alunos.length) {
            alunos[quantidade] = aluno;
            quantidade++;
            System.out.println("Aluno " + aluno.getNome() + " adicionado à turma " + codigo);
        } else {
            System.out.println("Turma cheia!");
        }
    }
    
    public void listarAlunos() {
        System.out.println("\n=== Turma " + codigo + " ===");
        for (int i = 0; i < quantidade; i++) {
            alunos[i].exibirDados();
            System.out.println("---");
        }
    }
}