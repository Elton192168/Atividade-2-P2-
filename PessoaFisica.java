public class PessoaFisica extends Contribuintes {

    private double gastos_saude;

    public PessoaFisica(String nome_contr, double renda_anual, double gastos_saude) {

        super(nome_contr, renda_anual);
        this.gastos_saude = gastos_saude;
    }

    public double getGastos_saude() {

        return gastos_saude;
    }

    public void setGastos_saude(double gastos_saude){

        this.gastos_saude = gastos_saude;
    }

    @Override

    public double calculo_imposto() {

        double renda = getRenda_anual();
        double imposto;
        double total_imposto;

        if(renda < 20000){

            imposto = renda * 0.15;
        }else{

           imposto = renda * 0.25;
        }

        total_imposto = imposto - getGastos_saude() * 0.50;

        return total_imposto;
    }
}