public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.println("---CUENTA 1---");
        System.out.println("Ingrese el nombre del titular de la cuenta:");
        scanner.nextLine();
        String T1 = scanner.nextLine();
        
        System.out.println("Ingrese el monto de la cuenta");
        double M1 = scanner.nextDouble();
        cuentabancaria c1=new cuentabancaria(T1, M1);    
        
        System.out.println("---CUENTA 2---");
        System.out.println("Ingrese el nombre del titular de la cuenta:");
        scanner.nextLine();
        String T2 = scanner.nextLine();
        
        System.out.println("Ingrese el monto de la cuenta");
        double M2 = scanner.nextDouble();
        cuentabancaria c2=new cuentabancaria(T2, M2);
        
    }
    
