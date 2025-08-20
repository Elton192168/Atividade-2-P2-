public abstract class Contribuintes {

    private String nome_contr;
    private double renda_anual;

    public Contribuintes(String nome_contr, double renda_anual) {

        this.nome_contr = nome_contr;
        this.renda_anual = renda_anual;
    }

    public String getNome_contr() {

        return nome_contr;
    }

    public void setNome_contr(String nome_contr) {

        this.nome_contr = nome_contr;
    }

    public double getRenda_anual() {

        return renda_anual;
    }

    public void setRenda_anual(double renda_anual) {

        this.renda_anual = renda_anual;
    }

    public abstract double calculo_imposto();
}