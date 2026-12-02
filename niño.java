public class niño {
    private String nombre;
    private int edad;
    private String ciudad;
    private String comportamiento;
    
    public niño(){
        this.nombre="sin nombre";
        this.edad=0;
        this.ciudad="sin ciudad";
        this.comportamiento="sn";
    }
    
    public niño(String nombre, int edad, String ciudad, String comportamiento){
        this.nombre=nombre;
        this.edad=edad;
        this.ciudad=ciudad;
        this.comportamiento=comportamiento;
    }
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        this.edad=edad;
    }
    
    public String getCiudad(){
        return ciudad;
    }
    public void setCiudad(String ciudad){
        this.ciudad=ciudad;
    }
    
    public String getComportamiento(){
        return comportamiento;
    }
    public void setComportamiento(String comportamiento){
        this.comportamiento=comportamiento;
    }
    
    public void MostrarInformacion(){
        System.out.println("nombre:" +nombre);
        System.out.println("Edad:" +edad);
        System.out.println("Ciudad:" +ciudad);
        System.out.println("comportamiento:" +comportamiento);
    }
}
