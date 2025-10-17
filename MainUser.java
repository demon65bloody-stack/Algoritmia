import java.util.Scanner;
class MainUser{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("¿cual es tu nombre?: ");
        String a = sc.nextLine();
        
        System.out.println("¿cual es tu edad?: ");
        int b = sc.nextInt();
        
        System.out.println("¿cual es tu correo?: ");
        String c = sc.nextLine();

        Usuario u1 = new Usuario(a, c, b);
u1.setNombre(a);
u1.setEdad(b);
u1.setCorreo(c);
        System.out.println("nombre: "+u1.Nombre()+ "edad :"+u1.Edad()+ "correo:"+u1.Correo());
    }
}