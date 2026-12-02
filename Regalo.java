public class Regalo {
    private String nombre;
    private String categoria;
    private int precio;
    private int cantidadDisponible;
    
    public Regalo(){
        this.nombre="sin nombre";
        this.categoria="sin categoria";
        this.precio=0;    
        this.cantidadDisponible=0;
    }
    
    public Regalo(String nombre, String categoria, int precio, int cantidadDisponible){
        this.nombre=nombre;
        this.categoria=categoria;
        this.precio=precio;
        this.cantidadDisponible=cantidadDisponible;
    }
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(String categoria){
        this.categoria=categoria;
    }
    
    public int getPrecio(){
        return precio;
    }
    public void setPrecio(int precio){
        this.precio=precio;
    }
    
    public int getCantidadDisponible(){
        return cantidadDisponible;
    }
    public void setCantidadDisponible(int cantidadDisponible){
        this.cantidadDisponible=cantidadDisponible;
    }
    
    public void MostrarInformacion(){
        System.out.println("nombre:" +nombre);
        System.out.println("Categoria:" +categoria);
        System.out.println("Precio:" +precio);
        System.out.println("Cantidad Disponible:" +cantidadDisponible);
    }
}
