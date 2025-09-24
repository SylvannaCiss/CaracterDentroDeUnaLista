
public class App {

    public static int Contar(String texto, char objetivo){ 

        if(texto.isEmpty()){
            return 0;
        }
        if(texto.charAt(0) == objetivo){
            return 1+ Contar(texto.substring(1), objetivo) + 1;
        }else{
            return Contar(texto.substring(1), objetivo);
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("La palabra Programación repite la letra o: "+ Contar("Programacion", 'o'));
        System.out.println("La palabra Muercielago repite la letra e: "+ Contar("murcielago", 'e'));
        System.out.println("La palabra Primos repite la letra i: "+ Contar("Primos", 'i'));
        System.out.println("La palabra Naranja repite la letra a: "+ Contar("Naranja", 'a'));
        System.out.println("La palabra Melatonina repite la letra o: "+ Contar("Melatonina", 't'));

    }
}

