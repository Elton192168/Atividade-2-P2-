import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Contribuintes> listaContribuintes = new ArrayList<>();

        System.out.print("Informe o número de contribuintes: ");
        int n = sc.nextInt();
        sc.nextLine(); // limpar buffer

        for (int i = 1; i <= n; i++) {
            System.out.println("\nContribuinte #" + i);
            System.out.print("Pessoa Física ou Jurídica (f/j)? ");
            String tipo = sc.nextLine();

            if (tipo.equalsIgnoreCase("f")) {
                // Ler dados Pessoa Física
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Renda anual: ");
                double renda = sc.nextDouble();

                System.out.print("Gastos com saúde: ");
                double gastos = sc.nextDouble();
                sc.nextLine(); // limpar buffer

                PessoaFisica pf = new PessoaFisica(nome, renda, gastos);
                listaContribuintes.add(pf);

            } else if (tipo.equalsIgnoreCase("j")) {
                // Ler dados Pessoa Jurídica
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Renda anual: ");
                double renda = sc.nextDouble();

                System.out.print("Número de funcionários: ");
                int funcionarios = sc.nextInt();
                sc.nextLine(); // limpar buffer

                PessoaJuridica pj = new PessoaJuridica(nome, renda, funcionarios);
                listaContribuintes.add(pj);

            } else {
                System.out.println("Tipo inválido! Tente novamente.");
                i--; // repetir esse contribuinte
            }
        }

        System.out.println("\n=== IMPOSTOS ===");
        double totalArrecadado = 0.0;

        for (Contribuintes c : listaContribuintes) {
            double imposto = c.calculo_imposto();
            System.out.println(c.getNome_contr() + ": R$ " + String.format("%.2f", imposto));
            totalArrecadado += imposto;
        }

        System.out.println("\nTOTAL DE IMPOSTO ARRECADADO: R$ " + String.format("%.2f", totalArrecadado));

        sc.close();
    }
}

