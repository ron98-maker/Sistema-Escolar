public class SistemaEscolar {
    public static void main(String[] args) {
        Professor prof1 = new Professor("Carlos Silva", "Matemática");
        Professor prof2 = new Professor("Ana Santos", "Português");
        
        Curso cursoMat = new Curso("Matemática Avançada");
        Curso cursoPort = new Curso("Literatura Brasileira");
        
        cursoMat.atribuirProfessor(prof1);
        cursoPort.atribuirProfessor(prof2);
        
        cursoMat.exibirInfo();
        cursoPort.exibirInfo();
        
        Aluno aluno1 = new Aluno("João Pedro", 101, 8.5, 7.0);
        Aluno aluno2 = new Aluno("Maria Clara", 102, 9.0, 8.5);
        Aluno aluno3 = new Aluno("Lucas Oliveira", 103, 6.5, 7.5);
        
        Turma turma1 = new Turma("3A", 5);
        turma1.adicionarAluno(aluno1);
        turma1.adicionarAluno(aluno2);
        turma1.adicionarAluno(aluno3);
        
        turma1.listarAlunos();
        
        IAvaliacao prova1 = new Prova("Matemática", 8.5);
        IAvaliacao prova2 = new Prova("História", 6.0);
        IAvaliacao trabalho1 = new Trabalho("Revolução Industrial", "Excelente");
        
        prova1.avaliar();
        prova2.avaliar();
        trabalho1.avaliar();
    }
}