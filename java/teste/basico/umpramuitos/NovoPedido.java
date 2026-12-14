package teste.basico.umpramuitos;

import infra.DAO;
import modelo.basico.Produto;
import modelo.basico.umpramuitos.ItemPedido;
import modelo.basico.umpramuitos.Pedido;

public class NovoPedido {

    public static void main(String[] args) {

        DAO<Object> dao = new DAO<>();

        Pedido pedido = new Pedido();
        Produto produto = new Produto("Ps5", 3999.99);
        ItemPedido item = new ItemPedido(pedido, produto, 5);

        dao.abrirT()
                .incluir(produto)
                .incluir(pedido)
                .incluir(item)
                .fecharT()
                .fechar();
    }
}
