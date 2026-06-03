package spring.boot.desafio.cnab.model;

public enum TipoTransacao {
    DEBITO(1, "DÉBITO", "Entrada", "+"),
    BOLETO(2, "BOLETO", "Saída", "-"),
    FINANCIAMENTO(3, "FINANCIAMENTO", "Saída", "-"),
    CREDITO(4, "CRÉDITO", "Entrada", "+"),
    RECEBIMENTO_EMPRESTIMO(5, "RECEBIMENTO EMPRÉSTIMO", "Entrada", "+"),
    VENDAS(6, "VENDAS", "Entrada", "+"),
    RECEBIMENTO_TED(7, "RECEBIMENTO TED", "Entrada", "+"),
    RECEBIMENTO_DOC(8, "RECEBIMENTO DOC", "Entrada", "+"),
    ALUGUEL(9, "ALUGUEL", "Saída", "-");

    private final int codigo;
    private final String descricao;
    private final String natureza;
    private final String sinal;

    TipoTransacao(int codigo, String descricao, String natureza, String sinal) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.natureza = natureza;
        this.sinal = sinal;
    }

    public static TipoTransacao fromCodigo(int codigo) {
        for (TipoTransacao tipo : TipoTransacao.values()) {
            if (tipo.codigo == codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Código de transação inválido: " + codigo);
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNatureza() {
        return natureza;
    }

    public String getSinal() {
        return sinal;
    }
}
