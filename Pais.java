import java.util.ArrayList;
import java.util.List;

public class Pais {
    private int id;
    private String nome;
    private String capital;
    private double area;
    private long populacao;
    private List<Estado> listaEstados;

    public Pais() {
        this.listaEstados = new ArrayList<>();
    }

    public Pais(int id, String nome, String capital, double area, long populacao) {
        this.id = id;
        this.nome = nome;
        this.capital = capital;
        this.area = area;
        this.populacao = populacao;
        this.listaEstados = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public long getPopulacao() {
        return populacao;
    }

    public void setPopulacao(long populacao) {
        this.populacao = populacao;
    }

    public List<Estado> getListaEstados() {
        return listaEstados;
    }

    public void setListaEstados(List<Estado> listaEstados) {
        this.listaEstados = listaEstados != null ? listaEstados : new ArrayList<>();
    }

    public void adicionarEstado(Estado estado) {
        if (estado != null) {
            this.listaEstados.add(estado);
        }
    }

    public void mostrarEstadosECapitais() {
        System.out.println("========== PAÍS: " + nome + " - ESTADOS E CAPITAIS ==========");
        for (Estado e : listaEstados) {
            System.out.println("Estado: " + e.getNomeEstado() + " (ID: " + e.getIdEstado() + ")");
            if (e.getCapital() != null) {
                System.out.println("  Capital: " + e.getCapital().getNomeCidade());
            } else {
                System.out.println("  Capital: não definida");
            }
            System.out.println("---");
        }
        System.out.println("=============================================================");
    }

    public void mostrarDados() {
        System.out.println(" DADOS DO PAÍS ");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Capital: " + capital);
        System.out.println("Área: " + area + " km²");
        System.out.println("População: " + populacao + " habitantes");
        System.out.println(" - ");
    }
}
