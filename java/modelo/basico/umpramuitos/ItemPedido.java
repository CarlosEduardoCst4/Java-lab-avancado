package modelo.basico.umpramuitos;

import modelo.basico.Produto;

import javax.persistence.ManyToOne;

public class ItemPedido  {

    private Long id;

    @ManyToOne
    private Pedido pedido;

    @ManyToOne
    private Produto produto;

    private int quantidade;

    private Double preco;
}
