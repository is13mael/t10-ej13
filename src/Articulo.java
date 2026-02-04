public class Articulo {
    private String codigo;
    private String descripcion;
    private double PrecioCompra;
    private double PrecioVenta;
    private int stock;

    public Articulo(String codigo, String descripcion, double PrecioCompra, double PrecioVenta, int stock){
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.PrecioCompra = PrecioCompra;
        this.PrecioVenta = PrecioVenta;
        this.stock = stock;
    }

    public String getcodigo(){
        return codigo;
    }
    
    public String getdescripcion(){
        return descripcion;
    }

    public double getPrecioCompra(){
        return PrecioCompra;
    }
    
    public double getPrecioVenta(){
        return PrecioVenta;
    }
    
    public int getstock(){
        return stock;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setPrecioCompra(double PrecioCompra){
        this.PrecioCompra = PrecioCompra;
    }

    public void setPrecioVenta(double PrecioVenta){
        this.PrecioVenta = PrecioVenta;
    }

    public void setstock(int stock){
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
                " | Descripción: " + descripcion +
                " | Compra: " + PrecioCompra + 
                " | Venta: " + PrecioVenta +
                " | Stock: " + stock;
    }
}
