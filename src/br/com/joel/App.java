package br.com.joel;

import br.com.joel.dao.ClienteDAO;
import br.com.joel.dao.IClienteDAO;
import br.com.joel.domain.Cliente;

import javax.swing.*;

public class App {

    private static IClienteDAO iClienteDAO;

    public static void main(String[] args) {

        iClienteDAO = new ClienteDAO();

        String opcao;

        do {

            opcao = JOptionPane.showInputDialog(
                    null,
                    "Digite:\n"
                            + "1 - Cadastrar\n"
                            + "2 - Consultar\n"
                            + "3 - Excluir\n"
                            + "4 - Editar\n"
                            + "5 - Sair",
                    "Cadastro",
                    JOptionPane.INFORMATION_MESSAGE);

            if (!isOpcaoValida(opcao)) {
                JOptionPane.showMessageDialog(
                        null,
                        "Opção inválida!");
                continue;
            }

            if (isCadastro(opcao)) {

                String dados = JOptionPane.showInputDialog(
                        null,
                        "Digite os dados:\nCPF, Nome, Telefone, Endereço, Número, Cidade, Estado");

                cadastrar(dados);

            } else if (isBuscar(opcao)) {

                String cpf = JOptionPane.showInputDialog(
                        null,
                        "Digite o CPF");

                buscar(cpf);

            } else if (isExcluir(opcao)) {

                String cpf = JOptionPane.showInputDialog(
                        null,
                        "Digite o CPF do cliente");

                excluir(cpf);

            } else if (isEditar(opcao)) {

                String dados = JOptionPane.showInputDialog(
                        null,
                        "Digite os dados:\nCPF, Nome, Telefone, Endereço, Número, Cidade, Estado");

                editar(dados);
            }

        } while (!isOpcaoSair(opcao));

        sair();
    }

    private static void cadastrar(String dados) {

        String[] dadosSeparados = dados.split(",");

        String cpf = dadosSeparados[0].trim();
        String nome = dadosSeparados[1].trim();
        String telefone = dadosSeparados[2].trim();
        String endereco = dadosSeparados[3].trim();
        String numero = dadosSeparados[4].trim();
        String cidade = dadosSeparados[5].trim();
        String estado = dadosSeparados[6].trim();

        Cliente cliente = new Cliente(
                cpf,
                nome,
                telefone,
                endereco,
                numero,
                cidade,
                estado);

        Boolean isCadastrado = iClienteDAO.cadastrar(cliente);

        if (isCadastrado) {
            JOptionPane.showMessageDialog(
                    null,
                    "Cliente cadastrado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Cliente já cadastrado!");
        }
    }

    private static void buscar(String cpf) {

        Cliente cliente = iClienteDAO.buscar(
                Long.parseLong(cpf));

        if (cliente != null) {

            JOptionPane.showMessageDialog(
                    null,
                    cliente.toString());

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente não encontrado!");
        }
    }

    private static void excluir(String cpf) {

        Cliente cliente = iClienteDAO.buscar(
                Long.parseLong(cpf));

        if (cliente != null) {

            iClienteDAO.excluir(
                    Long.parseLong(cpf));

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente excluído com sucesso!");

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente não encontrado!");
        }
    }

    private static void editar(String dados) {

        String[] dadosSeparados = dados.split(",");

        String cpf = dadosSeparados[0].trim();

        Cliente cliente = iClienteDAO.buscar(
                Long.parseLong(cpf));

        if (cliente == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente não encontrado!");

            return;
        }

        cliente.setNome(dadosSeparados[1].trim());
        cliente.setTelefone(
                Long.parseLong(dadosSeparados[2].trim()));
        cliente.setEndereco(dadosSeparados[3].trim());
        cliente.setNumero(dadosSeparados[4].trim());
        cliente.setCidade(dadosSeparados[5].trim());
        cliente.setEstado(dadosSeparados[6].trim());

        iClienteDAO.editar(cliente);

        JOptionPane.showMessageDialog(
                null,
                "Cliente atualizado com sucesso!");
    }

    private static boolean isCadastro(String opcao) {
        return "1".equals(opcao);
    }

    private static boolean isBuscar(String opcao) {
        return "2".equals(opcao);
    }

    private static boolean isExcluir(String opcao) {
        return "3".equals(opcao);
    }

    private static boolean isEditar(String opcao) {
        return "4".equals(opcao);
    }

    private static boolean isOpcaoSair(String opcao) {
        return "5".equals(opcao);
    }

    private static boolean isOpcaoValida(String opcao) {
        return "1".equals(opcao)
                || "2".equals(opcao)
                || "3".equals(opcao)
                || "4".equals(opcao)
                || "5".equals(opcao);
    }

    private static void sair() {
        JOptionPane.showMessageDialog(
                null,
                "Até logo!");
        System.exit(0);
    }
}