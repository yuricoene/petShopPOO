package Sistema;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - admin");
        System.out.println("2 - usuário");
        int opcao = sc.nextInt();
    if(opcao == 1){
    UsuarioMain.main(null);

    }else if(opcao == 2){
    Main.main(null);

        sc.close();


}
}
}

