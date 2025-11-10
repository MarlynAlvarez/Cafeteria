
package espoch.edu.ec.cafeteria.Clases;

import espoch.edu.ec.cafeteria.enumeracion.EstadoPedido;


public class Pedido {
    
    //Atributos
    public int idPedido=0;
    public EstadoPedido estadoPedido;
    public double descuento;
    public String motivoCancelado;
    public String observacionPedido;
    public double total=0;
    public String fecha;
    public ItemPedido[] items=new ItemPedido[2];
    //Metodos

    public Pedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
        this.idPedido = this.idPedido+1;
        
    }
    
    public boolean añadirObservacion(String observacion){ 
        observacionPedido=observacion;
        return false;
    }
    
    public boolean cambiarEstado(EstadoPedido nuevoEstado){
        boolean respuesta=true;
        if(nuevoEstado==EstadoPedido.ENTREGADO && this.estadoPedido!=EstadoPedido.LISTO){
            respuesta=false;
        } else{
            this.estadoPedido=nuevoEstado;
        }
        return respuesta;
    }
    
    public boolean cancelar(String motivo){
        boolean respuesta=false;
        if(motivo!=null){
            this.estadoPedido=EstadoPedido.CANCELADO;
            this.motivoCancelado=motivo;
            respuesta=true;
        }
        return respuesta;
    }
    
    public double calcDescuento(double porcentaje){
        total=calcTotal();
        descuento=total*porcentaje;
        return this.total=total-descuento;
    }
    
    public double calcTotal(){
        double total=0;
        for(int i=0;i<items.length;i++){
            total=total+this.items[i].precio;
        }
        return total;
    }
    
    public boolean agregarItems(ItemPedido item){
        boolean respuesta=false;
        for(int i=0;i<items.length;i++){            
            if (this.items[i]==null){ 
                this.items[i]=item;
                respuesta=true;
                break;
            }
        }
      return respuesta;  
    }
    
    public boolean eliminarItems(ItemPedido elimItem){
        boolean respuesta=false;
        for(int i=0;i<items.length;i++){
            if (items[i]==elimItem){
                items[i]=null;
                respuesta=true;
            }
        }
        return respuesta;
    }

    @Override
    public String toString() {
        return "Pedido{" + "idPedido=" + idPedido + ", estadoPedido=" + estadoPedido + ", descuento=" + descuento + ", motivoCancelado=" + motivoCancelado + ", total=" + this.total + ", fecha=" + fecha + ", items=" + items[0].precio + '}';
    }
}
