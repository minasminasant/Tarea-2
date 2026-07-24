public class main{

public static void main(String[] args){

    CuentaBancaria cuenta1 = new CuentaBancaria( "Santiago Morales","26618", 1000.0);
    CuentaBancaria cuenta2 = new CuentaBancaria("Luis Morales","26619",2000.0);

    System.out.println(" Cuenta 1");
    cuenta1.depositar(500.0);
    
    boolean PuedoRetirar = cuenta1.retirar(100.0);

    if(PuedoRetirar == true) {
        System.out.println("Se logro realizar su retiro");
    } 
    else{
        System.out.println("Se a producido un error por no tener suficiente dinero para retirar");  
    }

    System.out.println("Saldo Final de santiago:" + cuenta1.ConsultarSaldo());

    System.out.println(" Cuenta 2");
    for(int i = 0; i < 3; i++) {
    cuenta2.depositar(1090.0);
     System.out.println("Deposito a sido completado");   
    }

    System.out.println("Saldo Final de Luis:" + cuenta2.ConsultarSaldo());
    }
}