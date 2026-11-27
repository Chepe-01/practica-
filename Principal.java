public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
       System.out.println("---CUENTA 1---");
        System.out.println("Ingrese el nombre del titular de la cuenta:");
        String T1 = scanner.nextLine();

        System.out.println("Ingrese el monto de la cuenta");
        double M1 = scanner.nextDouble();
        scanner.nextLine();

        cuentabancaria c1 = new cuentabancaria(T1, M1);

        System.out.println("Ingrese cuanto desea depositar");
        double cantidad1 = scanner.nextDouble();
        scanner.nextLine();
        c1.DepositarMonto(cantidad1);
        c1.getMonto();
        System.out.println("Monto: " +c1.getMonto());
        System.out.println("Ingrese el monto que desea retirar");
        double R1 = scanner.nextDouble();
        scanner.nextLine();
        c1.RetirarMonto(R1);
        c1.getMonto();
        
        c1.mostrarDatos();

        
        System.out.println("---CUENTA 2---");
        System.out.println("Ingrese el nombre del titular de la cuenta:");
        String T2 = scanner.nextLine();

        System.out.println("Ingrese el monto de la cuenta");
        double M2 = scanner.nextDouble();
        scanner.nextLine();

        cuentabancaria c2 = new cuentabancaria(T2, M2);

        System.out.println("Ingrese cuanto desea depositar");
        double cantidad2 = scanner.nextDouble();
        scanner.nextLine();
        c2.DepositarMonto(cantidad2);
        c2.getMonto();

        System.out.println("Ingrese el monto que desea retirar");
        double R2 = scanner.nextDouble();
        scanner.nextLine();
        c2.RetirarMonto(R2);
        c2.mostrarDatos();

        
        System.out.println("---CUENTA 3---");
        System.out.println("Ingrese el nombre del titular de la cuenta:");
        String T3 = scanner.nextLine();

        System.out.println("Ingrese el monto de la cuenta");
        double M3 = scanner.nextDouble();
        scanner.nextLine();

        cuentabancaria c3 = new cuentabancaria(T3, M3);

        System.out.println("Ingrese cuanto desea depositar");
        double cantidad3 = scanner.nextDouble();
        scanner.nextLine();
        c3.DepositarMonto(cantidad3);
        c3.getMonto();

        System.out.println("Ingrese el monto que desea retirar");
        double R3 = scanner.nextDouble();
        scanner.nextLine();
        c3.RetirarMonto(R3);

        c3.mostrarDatos();

        ArrayList<cuentabancaria> c = new ArrayList<>();
        c.add(c1);
        c.add(c2);
        c.add(c3);
        
        
        
    }
        
    }
