package model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Cupom {
    private String codigo;
    private TipoCupom tipo;
    private double valor;
    private LocalDate dataValidade;
    private Set<String> clientesUtilizados;

    //Construtor da classe
    public Cupom(String codigo, TipoCupom tipo, double valor, LocalDate dataValidade) {
        this.codigo = codigo.trim().toUpperCase();
        this.tipo = tipo;
        this.valor = valor;
        this.dataValidade = dataValidade;
        this.clientesUtilizados = new HashSet<>();
    }

    //Sobrecarga do construtor para contemplar a lista com os clientes que utilizaram o cupom
    public Cupom(String codigo, TipoCupom tipo, double valor, LocalDate dataValidade, Set<String> clientesUtilizados) {
        this.codigo = codigo.trim().toUpperCase();
        this.tipo = tipo;
        this.valor = valor;
        this.dataValidade = dataValidade;
        this.clientesUtilizados = clientesUtilizados != null ? new HashSet<>(clientesUtilizados) : new HashSet<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public TipoCupom getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public Set<String> getClientesUtilizados() {
        return clientesUtilizados;
    }

    public boolean foiUtilizadoPor(String clienteId) {
        //Verifica se o ID não é nulo
        if (clienteId == null) return false;
        //Vericica se o cupom foi usado pelo cliente
        return clientesUtilizados.contains(clienteId.trim().toUpperCase());
    }

    public void marcarComoUtilizado(String clienteId) {
        //Se o ID não for nulo e não for um ID com somente espaços vazios, então ele é válido
        if (clienteId != null && !clienteId.trim().isEmpty()) {
            clientesUtilizados.add(clienteId.trim().toUpperCase());
        }
    }

    @Deprecated
    public boolean isUtilizado() {
        return !clientesUtilizados.isEmpty();
    }

    @Deprecated
    public void marcarComoUtilizado() {
        // Mantido para retrocompatibilidade, mas idealmente usa-se por clienteId
    }

    public boolean isValido() {
        return dataValidade == null || !LocalDate.now().isAfter(dataValidade);
    }

    public boolean isValidoParaCliente(String clienteId) {
        //Verifica se o cupom não passou da data de validade
        if (!isValido()) {
            return false;
        }
        if (clienteId != null && foiUtilizadoPor(clienteId)) {
            return false; // Uso único por cliente
        }
        //Se o usuário não for nulo, o cupom estar ativo e ele não foi utilizado pelo cliente, então ele é válido
        return true;
    }

    public double calcularDesconto(double subtotal) {
        if (!isValido() || subtotal <= 0) {
            return 0.0;
        }
        //Se o tipo do cupom for percentual, retorna a porcentagem de desconto
        if (tipo == TipoCupom.PERCENTUAL) {
            return subtotal * (valor / 100.0);
        } else {
            //Se não for percentual, impede que o desconto seja maior que o valor da compra
            return Math.min(valor, subtotal);
        }
    }
}
