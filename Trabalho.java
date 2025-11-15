class Trabalho implements IAvaliacao {
    private String tema;
    private String conceito;
    
    public Trabalho(String tema, String conceito) {
        this.tema = tema;
        this.conceito = conceito;
    }
    
    @Override
    public void avaliar() {
        System.out.println("Trabalho sobre " + tema + " - Conceito: " + conceito);
    }
}