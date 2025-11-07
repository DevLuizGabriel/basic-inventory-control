import javax.swing.*;

//public class Produto Cria a classe Produto e o public permite que ela possa ser acessada por outra classe.
public class Produto {
    //-----------------------------------------------------
    //Define os atributos, e o private permite que só pode ser acessado dentro da própria classe.
    private Integer codigo;

    private String descricao;

    private double precoVenda;

    private double precoCusto;

    private double saldoEstoque;

    //-----------------------------------------------------
    //public void vender cria o metodo vender e diz que ele é publico para sera acessado por outra classe e nao vai retornar nenhum valor
    //double quantidadeVendida define o como de tipo real e vai receber a quantidade vendida
    //saldoEstoque recebe a subtração do saldoEstoque e da quantidadeVendida, tudo isso definido na classe principal
    public void vender(double quantidadeVendida) {
        saldoEstoque = saldoEstoque - quantidadeVendida;
    }

    //-----------------------------------------------------
    //public void alterarPreco cria o metodo alterarPreco e diz que ele é publico para sera acessado por outra classe e nao vai retornar nenhum valor
    //double novoPrecoCusto define o como de tipo real e vai receber o novo preco de custo na classe principal
    //precoCusto recebe o novo  preco definido na classe principal
    //precoVenda recebe o valor de precoCusto multiplicado por 1.50 (acréscimo de 50%)
    public void alterarPreco(double novoPrecoCusto) {
        precoCusto = novoPrecoCusto;
        precoVenda = precoCusto * 1.50;
    }

    //-----------------------------------------------------
    //public void setCodigo cria o metodo setCodigo e diz que ele é publico para sera acessado por outra classe e nao vai retornar nenhum valor
    //Integer codigo_ define o como de tipo inteiro e vai receber o codigo na classe principal
    //this.codigo recebe o valor da variavel local codigo_ e se refere ao atributo codigo do objeto, e nao da variavel local
    public void setCodigo(Integer codigo_) {
        this.codigo = codigo_;
    }

    //-----------------------------------------------------
    //public void setDescricao cria o metodo setDescricao e diz que ele é publico para sera acessado por outra classe e nao vai retornar nenhum valor
    //String descricao_ define o como do tipo caractere e vai receber a descricao na classe principal
    //this.descricao recebe o valor da variavel local descricao_ e se refere ao atributo descricao do objeto, e nao da variavel local
    public void setDescricao(String descricao_) {
        this.descricao = descricao_;
    }

    //-----------------------------------------------------
    //public String getDescricao cria o metodo getDescricao e diz que ele é publico para ser acessado por outra classe, e retorna os valores em formato String
    //getDescricao() nao recebe nada, pois ele retorna o atributo descricao do objeto
    //return this.descricao retorna o atributo descricao do objeto
    // ele é get justamente por isso, eu preciso acessar esse valor retornado, para imprimir ele na classe principal
    public String getDescricao() {
        return this.descricao;
    }

    //-----------------------------------------------------
    //public void setPrecoVenda cria o metodo setPrecoVenda e diz que ele é publico para sera acessado por outra classe e nao vai retornar nenhum valor
    //double venda_ define o como de tipo real e vai receber o preco de venda na classe principal
    //if (venda_ <0) {throw new IllegalArgumentException("");} se a variavel venda_ for menor que 0, interrompe a execução do programa e lança uma excessao com a mensagem definida entre ""
    //this.precoVenda = venda_ recebe o valor da variavel local venda_ e se refere ao atibuto precoVenda do objeto e nao da variavel local
    public void setPrecoVenda(double venda_) {
        if (venda_ < 0) {
            throw new IllegalArgumentException("O preço de venda não pode ser negativo.");
        }
        this.precoVenda = venda_;
    }

    //-----------------------------------------------------
    //public double getPreco cria o o metodo getPrecoVenda e diz que ele é publico para ser acessado por outra classe, e retorna os valores em formato double
    //getPrecoVenda() nao recebe nada, pois ele retorna o atributo precoVenda do objeto
    //return this.precoVenda retorna o atributo precoVenda do objeto
    // ele é get justamente por isso, eu preciso acessar esse valor retornado, para imprimir ele na classe principal
    public double getPrecoVenda() {
        return this.precoVenda;
    }

    //-----------------------------------------------------
    //public void setPrecoCusto cria o metodo setPrecoCusto e diz que ele é publico para ser acessado por outra classe e nao vai retornar nenhum valor
    //double custo_ define o como de tipo real e vai receber o preco de custo na classe principal
    //this.precoCusto = custo_ recebe o valor da variavel local custo_ e se refere ao atributo precoCusto do objeto e nao da variavel local
    public void setPrecoCusto(double custo_) {
        this.precoCusto = custo_;
    }

    //-----------------------------------------------------
    //public void setSaldoEstoque cria o metodo setSaldoEstoque e diz que ele é public para ser acessado por outra classe, e nao vai retornar nenhum valor
    //double estoque_ define o como de tipo real e vai receber o saldo do estoque na classe principal
    //this.SaldoEstoque recebe o valor da variavel local estoque_ e se refere ao atributo do objeto e nao da variavel local
    public void setSaldoEstoque(double estoque_) {
        this.saldoEstoque = estoque_;
    }

    //-----------------------------------------------------
    //public double getSaldoEstoque cria o metodo getSaldoEstoque e diz que ele é publico para ser acessado por outra classe, e retorna os valores em formato double
    //getSaldoEstoque() nao recebe nada, pois ele retorna o atributo saldoEstoque do objeto
    //return this.saldoEstoque retorna o atributo saldoEstoque do objeto
    public double getSaldoEstoque() {
        return this.saldoEstoque;
    }


    }
