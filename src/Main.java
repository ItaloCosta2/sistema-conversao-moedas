import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        try {

            int option = -1;

            double valor = 0;
            String moedaOrigem = "";
            String moedaDestino = "";

            double taxaDolar = 5.14;
            double taxaEuro = 6.07;
            double taxaLibra = 6.96;

            while (option != 0) {

                var menu = """
                        OPÇÕES

                        1 - Digitar Valor
                        2 - Escolher Moeda de Origem
                        3 - Escolher Moeda de Destino
                        4 - Visualizar Transferência

                        0 - Sair
                        """;

                option = Integer.parseInt(JOptionPane.showInputDialog(menu));

                switch (option) {

                    case 1:
                        valor = Double.parseDouble(
                                JOptionPane.showInputDialog("Digite o valor para a transferência"));
                        break;

                    case 2:
                        moedaOrigem = JOptionPane.showInputDialog(
                                "Digite a moeda de origem (Dolar, Euro, Libra)");
                        break;

                    case 3:
                        moedaDestino = JOptionPane.showInputDialog(
                                "Digite a moeda de destino (Dolar, Euro, Libra)");
                        break;

                    case 4:

                        double valorConvertido = 0;

                        if (moedaDestino.equalsIgnoreCase("Dolar")) {
                            valorConvertido = valor / taxaDolar;
                        } else if (moedaDestino.equalsIgnoreCase("Euro")) {
                            valorConvertido = valor / taxaEuro;
                        } else if (moedaDestino.equalsIgnoreCase("Libra")) {
                            valorConvertido = valor / taxaLibra;
                        } else {
                            JOptionPane.showMessageDialog(null, "Moeda inválida.");
                            break;
                        }

                        JOptionPane.showMessageDialog(null,
                                String.format("""
                                        Dados da Conversão:
                                        Valor Original: %.2f
                                        Moeda Destino: %s
                                        Valor Convertido: %.2f
                                        """,
                                        valor, moedaDestino, valorConvertido));
                        break;

                    case 0:
                        JOptionPane.showMessageDialog(null, "Saindo do programa...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null,
                                "Opção inválida.",
                                "ERRO",
                                JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Erro: " + e.getMessage(),
                    "ERRO",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}