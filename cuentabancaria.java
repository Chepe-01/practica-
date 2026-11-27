public class cuentabancaria {
    private String Titular;
    private double Monto;
    
    public cuentabancaria(){
        this.Titular="sin titular";
        this.Monto=0;
    }
    
    public cuentabancaria(String Titular, double Monto){
        this.Titular=Titular;
        this.Monto=Monto;
    }
    
    public String getTitular(){
        return Titular;
    }
    public void setTitular(String Titular){
        this.Titular=Titular;
    }
    
    public double getMonto(){
        return Monto;
    }
    public void setMonto(double Monto){
        this.Monto=Monto;
    }
    
    
    public void DepositarMonto(double Cantidad){
        if(Cantidad>0){
            Monto+=Cantidad;
            System.out.println("Deposito realizado");
        }else{
            System.out.println("la cantidad a depositar tiene que ser mayor a cero");
        }
    }
    
    public void RetirarMonto(double retiro){
        if(retiro<=Monto){
            Monto-=retiro;
            System.out.println("retiro realizado con exito :)");
        }else{
            System.out.println("Saldo insuficinte :(");
            
        }
        public void mostrarDatos(){
        System.out.println("El nombre del Titular es:" +Titular);
        System.out.println("El saldo actual es de:"+Monto);     
    }
    }
