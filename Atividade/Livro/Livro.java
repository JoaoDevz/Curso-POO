package Atividade.Livro;

public class Livro implements Publicacao {

    private String Titulo;
    private String Autor;
    private int TotPaginas;
    private int PagAtual;
    private boolean aberto;
    private Pessoa leitor;

    public Livro(String titulo, String autor, int totPaginas, Pessoa leitor) {
        this.Titulo = titulo;
        this.Autor = autor;
        this.TotPaginas = totPaginas;
        this.aberto = false;
        this.PagAtual = 0;
        this.leitor = leitor;
    }

    public String getTitulo(){
        return this.Titulo;
    }

    public void setTitulo(String titulo){
        this.Titulo = Titulo;
    }

    public String getAutor(){
        return this.Autor;
    }

    public void setAutor(String autor){
        this.Autor = autor;
    }

    public int getTotPaginas(){
        return this.TotPaginas;
    }

    public void setTotPaginas(int totPaginas){
        this.TotPaginas = totPaginas;
    }

    public int getPagAtual(){
        return this.PagAtual;
    }

    public void setPagAtual(int pagAtual){
        this.PagAtual = pagAtual;
    }

    public boolean getAberto(){
        return this.aberto;
    }

    public void setAberto(boolean aberto){
        this.aberto = aberto;
    }

    public Pessoa getLeitor(){
        return this.leitor;
    }

    public void setLeitor(Pessoa leitor){
        this.leitor = leitor;
    }

    //Metodo Publico



    public String detalhes() {
        return "Livro{" +
                "Titulo='" + Titulo + '\'' +
                ", Autor='" + Autor + '\'' +
                ", TotPaginas=" + TotPaginas +
                ", PagAtual=" + PagAtual +
                ", aberto=" + aberto +
                ", leitor=" + leitor.getNome()  +
                '}';
    }

    @Override
    public void abrir() {
        this.aberto = true;

    }

    @Override
    public void fechar() {
        this.aberto = false;

    }

    @Override
    public void folhear(int p) {
        if (p > this.TotPaginas){
            this.PagAtual = 0;
        }else{
            this.PagAtual = p;
        }

    }

    @Override
    public void avançarPag() {
        this.PagAtual++;

    }

    @Override
    public void voltarPag() {
        this.PagAtual--;

    }
}
