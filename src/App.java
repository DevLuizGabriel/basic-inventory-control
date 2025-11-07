//importa a biblioteca javax.swing,*
import javax.swing.*;
//-----------------------------------------------------
//public class Produto Cria a classe App e o public permite que ela possa ser acessada por outra classe.
public class App {
//-----------------------------------------------------
    //cria o metodo main, diz que ele é publico, e statico, ele pertence a classe e nao a um objeto
    //Strings[] args indica que args é uma array que armazena strings passados pela linha de comando
    public static void main(String[] args )  {  NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto01.setDescricao, produto01 é meu objeto e o setDescricao o meu metodo definido na classe Produto, e "fone de ouvido" define o valor da variavel descricao_
            produto01.setDescricao("Fone de ouvido");
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto01.precoVenda = 80.00; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto01.setPrecoVenda, produto01 é meu objeto e o setPrecoVenda o meu metodo definido na classe Produto, e o 80,00 define o valor da variavel venda_
            produto01.setPrecoVenda(80.00);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto01.precoCusto = 40.0; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto01.setPrecoCusto, produto01 é meu objeto e o setPrecoCusto o meu metodo definido na classe Produto, e o 40,00 define o valor da variavel custo_
            produto01.setPrecoCusto(40.0);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto01.saldoEstoque = 5; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto01.setSaldoEstoque, produto01 é meu objeto e o setSaldoEstoque o meu metodo definido na classe Produto, e o 5 define o valor da variavel estoque_
            produto01.setSaldoEstoque(5);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------





//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //Produto é a classe e produto02 o objeto, = new Produto() cria um objeto chamado produto02 da classe Produto
        Produto produto02 = new Produto(); //new cria um objeto novo
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto02.codigo = 5; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto02.setCodigo, produto02 é meu objeto e o setCodigo o meu metodo definido na classe Produto, e o 5 define o valor da variavel codigo_
            produto02.setCodigo(5);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto02.descricao = "Mackbook"; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto02.setDescricao, produto02 é meu objeto e o setDescricao o meu metodo definido na classe Produto, e "Macbook" define o valor da variavel descricao_
            produto02.setDescricao("Macbook");
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto02.precoVenda = 4000.00; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto02.setPrecoVenda, produto02 é meu objeto e o setPrecoVenda o meu metodo definido na classe Produto, e o 4000.00 define o valor da variavel venda_
            produto02.setPrecoVenda(4000.00);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            //produto02.precoCusto = 2500.0; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto02.setPrecoCusto, produto02 é meu objeto e o setPrecoCusto o meu metodo definido na classe Produto, e o 2500.00 define o valor da variavel custo_
            produto02.setPrecoCusto(2500.0);
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------
            // produto02.saldoEstoque = 1; // JEITO PUBLICO QUE NAO ESTA NOS PRINCIPIOS DO ENCAPSULAMENTO
            //produto02.setSaldoEstoque, produto02 é meu objeto e o setSaldoEstoque o meu metodo definido na classe Produto, e o 1 define o valor da variavel estoque_
            produto02.setSaldoEstoque(1);
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto01.getDescricao() + " - Saldo = " + produto01.getSaldoEstoque());
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto02.getDescricao() + " - Saldo = " + produto02.getSaldoEstoque());
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //produto01 é o objeto, e vender o metodo, 1.0 o valor da variavel quantidadeVendida la dentro da classe Produto
        produto01.vender(1.0); // ENCAPSULAMENTO, vc joga isso dentro de um metodo, e deixa o codigo mais clean
        // produto01.saldoEstoque - produto01.saldoEstoque -1.0; <---- Errado do ponto de vista em Orientação a Objetos.
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto01.getDescricao() + " - Saldo = " + produto01.getSaldoEstoque());
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto02.getDescricao() + " - Saldo = " + produto02.getSaldoEstoque());
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //produto02 é o objeto, e alterarPreco o metodo, 3800.00 o valor da variavel novoPrecoCusto la dentro da classe Produto
        produto02.alterarPreco(3800.00);
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto01.getDescricao() + " - Saldo = " + produto01.getSaldoEstoque() + " - " + produto01.getPrecoVenda());
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //JOptionPane,showMessageDialog cria uma caixa de dialogo que mostra uma mensagem, null indica que a caixa é independente nao dependente de outra janela, e o resto é literalmente oque vc quer imprimir na mensagem
        JOptionPane.showMessageDialog(null, "O produto é: " + produto02.getDescricao() + " - Saldo = " + produto02.getSaldoEstoque() + " - " + produto02.getPrecoVenda());

    }

}






