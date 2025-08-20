public class PessoaJuridica extends Contribuintes {

        private int funcionario;

        public PessoaJuridica(String nome_contr, double renda_anual, int funcionario) {

            super(nome_contr, renda_anual);
            this.funcionario = funcionario;
        }

        public int getFuncionario() {

            return funcionario;
        }

        public void setFuncionario(int funcionario) {

            if(funcionario > 0){

                this.funcionario = funcionario;
            }else{

                System.out.println("Erro");
            }
        }

        public double calculo_imposto() {

            double renda = getRenda_anual();
            double imposto;
            double total_imposto;

            if(getFuncionario() <= 10){

                total_imposto = renda * 0.16;
            }else{
                total_imposto = renda * 0.14;
            }
            return total_imposto;
        }
}
