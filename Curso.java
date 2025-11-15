class Curso {
    private String nomeCurso;
    private Professor professor; // ASSOCIAÇÃO: Professor existe independentemente
    
    public Curso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }
    
    public void atribuirProfessor(Professor prof) {
        this.professor = prof;
    }
    
    public void exibirInfo() {
        System.out.println("\nCurso: " + nomeCurso);
        if (professor != null) {
            System.out.println("Professor: " + professor.getNome() + 
                             " - Especialidade: " + professor.getEspecialidade());
        }
    }
}