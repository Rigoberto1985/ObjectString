import java.util.Locale;

public class Main{//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public void main(String[] args) {

    //==Manejo de objetos String en Java

    String x1 = "Hola";
    String x2 = "Hola";
    System.out.println("s1 == s2 -> "+ (x1 + x2 )); // True todos apuntan al mismo objetivo en el String Pool

    //String creado con un new (nuevo objeto en memeria heap)
    String x3 = new String("Hola");
    System.out.println("s1 == s3 -> " +(x1 == x3));
    System.out.println("s1.equals(s3) -> "+ x1.equals(x3));

    //Inmutabilidad String
    String texto = "java";
    texto.concat("Es genial"); //modifica el origen
    System.out.println("\nTexto original (inmutable): "+ texto);
    texto = texto.concat("es genial");
    texto += "es genial +++";
    texto += "en web";
    texto += "y en aplicacion";
    texto += "de escritorio";
    texto = texto.replace("+++", "fff");
    System.out.println("Texto Reasignado: " + texto);

    //Problema de concatenacion en bucles
    String concatMal = "";
    for (int i = 0; i < 5; i++){
        concatMal += i + " ";  // Crea un nuevo objeto String en cada interacion
    }
    System.out.println("\nConcatenacion ineficiente:" + concatMal);

    //Uso corecto con StringBuiler (mutable)
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i <5; i++){
        sb.append(i).append("").append("Hola").append("Como Estas")
                .append("c")
                .append("v");

    }
    System.out.println("Concatenemiento eficiente con StringBuiler: " +sb.toString());

    //Comparacion de rendimineto (Ejemplo bacico)
    long inicio1 = System.nanoTime();
    String test1 = " ";
    for (int i = 0; i < 100; i++){
        test1 += i; // mala plactica
    }
    long fin1 = System.nanoTime();

    long inicio2 = System.nanoTime();
    StringBuilder test2 = new StringBuilder();
    for (int i=0; i < 100; i++){
        test2.append(i);
    }
    long fin2 = System.nanoTime();

    System.out.println("\nTimepo concatenacion String(sn): " +(fin1 - inicio1));
    System.out.println("Teimpo concatenacion con String (ns): " + (fin2 - inicio2));

    //StringBuffer (Similar a StringBuider pero sincronisado -> seguro en hilos)
    StringBuffer sbf = new StringBuffer("Thread-Safe ");
    sbf.append("pero mas lento");
    System.out.println("\nUso de StringBuffer: "+sbf);

    //Decalracion de String
    String s1 = "java";
    String s2 = "java";
    String s3 = new String("jav");
    String s4 = new String("java");
    String s5 = new String("java").intern();


    }
}
