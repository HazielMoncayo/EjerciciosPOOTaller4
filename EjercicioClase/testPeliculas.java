package Clases.EjercicioClase;

import java.util.*;

public class testPeliculas {

    public static void buscarList (List<Pelicula> peliculas){
        Scanner sc = new Scanner(System.in);
        boolean encontrado = false;

        System.out.print("Ingrese el nombre de la película que desee buscar en la lista: ");
        String nomPeli = sc.nextLine();

        for(Pelicula x : peliculas){
            if (x.getNombre().equalsIgnoreCase(nomPeli)){
                System.out.println(x);
                encontrado = true;
                return;
            }
        }
        if(!encontrado){
            System.out.println("La película no se encunetra registrada");
        }
    }

    public static void buscarHash (Set<Pelicula> peliculas){
        Scanner sc = new Scanner(System.in);
        boolean encontado = false;

        System.out.print("Ingrese el nombre de la película que desea bsucar dentro del HashSet: ");
        String nomPeli = sc.nextLine();

        for(Pelicula x : peliculas){
            if (x.getNombre().equalsIgnoreCase(nomPeli)){
                System.out.println(x);
                encontado = true;
            }
        }
        if (!encontado){
            System.out.println("No se encunetra registrado el libro");
        }
    }

    public static void buscarMap (Map<String, List<Pelicula>> peliculas){
        Scanner sc = new Scanner(System.in);
        boolean encontrado = false;

        System.out.print("Ingrese el nombre de la película que desee buscar en el Map: ");
        String nomPeli = sc.nextLine();

        for(List<Pelicula> lista : peliculas.values()){
            for (Pelicula x : lista){
                if (x.getNombre().equalsIgnoreCase(nomPeli)){
                    System.out.println(x);
                    encontrado = true;
                }
            }
        }
        if (!encontrado){
            System.out.println("La película no se encunetra registrada...");
        }
    }

    public static void ingresarEnList (List<Pelicula> peliculas){
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a ingresar los datos de la película dentro de la lista.");
        System.out.print("Ingrese el nombre: ");
        String nom = sc.nextLine();
        System.out.print("Ingrese el director: ");
        String direc = sc.nextLine();
        System.out.print("Ingrese el genero: ");
        String gene = sc.nextLine();
        System.out.print("Ingrese la duración: ");
        double dura = sc.nextDouble();
        System.out.print("Ingrese el año de estreno: ");
        int anio = sc.nextInt();
        System.out.print("Ingrese el rating: ");
        double rati = sc.nextDouble();
        peliculas.add(new Pelicula(nom, direc, gene, dura, anio, rati));
    }

    public static void ingresarEnHash (Set<Pelicula> peliculas){
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a ingresar los datos de la película dentro de el HashSet.");
        System.out.print("Ingrese el nombre: ");
        String nom = sc.nextLine();
        System.out.print("Ingrese el director: ");
        String direc = sc.nextLine();
        System.out.print("Ingrese el genero: ");
        String gene = sc.nextLine();
        System.out.print("Ingrese la duración: ");
        double dura = sc.nextDouble();
        System.out.print("Ingrese el año de estreno: ");
        int anio = sc.nextInt();
        System.out.print("Ingrese el rating: ");
        double rati = sc.nextDouble();
        peliculas.add(new Pelicula(nom, direc, gene, dura, anio, rati));
    }

    public static void ingresarEnMap (Map<String, List<Pelicula>> peliculas){
        Scanner sc = new Scanner(System.in);
        boolean encontrado = false;

        System.out.println("Vamos a ingresar los datos de la película dentro de el Map.");
        System.out.print("Ingrese el nombre: ");
        String nom = sc.nextLine();
        System.out.print("Ingrese el director: ");
        String direc = sc.nextLine();
        System.out.print("Ingrese el genero: ");
        String gene = sc.nextLine();
        System.out.print("Ingrese la duración: ");
        double dura = sc.nextDouble();
        System.out.print("Ingrese el año de estreno: ");
        int anio = sc.nextInt();
        System.out.print("Ingrese el rating: ");
        double rati = sc.nextDouble();
        sc.nextLine();

        Pelicula pelinueva = new Pelicula(nom, direc, gene, dura, anio, rati);
        System.out.print("Ingrese el género principal de la película: ");
        String genetot = sc.nextLine();

        if (!peliculas.containsKey(genetot)){
            peliculas.put(genetot, new ArrayList<>());
        }
        peliculas.get(genetot).add(pelinueva);
    }

    public static void ordenarListDuracion (List<Pelicula> peliculas){
        Collections.sort(peliculas, Comparator.comparingDouble(Pelicula::getDuracion));
        System.out.println("Ordenado por duración: ");

        for (Pelicula x : peliculas){
            System.out.println(x);
        }
    }

    public static void recorrerTree (TreeSet<Pelicula> peliculas){
        for (Pelicula x : peliculas){
            System.out.println(x);
        }
    }

    public static void recorrerList (List<Pelicula> peliculas){
        for (Pelicula x : peliculas){
            System.out.println(x);
        }
    }

    public static void recorrerHash (Set<Pelicula> peliculas){
        for (Pelicula x : peliculas){
            System.out.println(x);
        }
    }

    public static <K,V> void recorrerMap (Map<K,V> mapa){
        for(K indice : mapa.keySet()){
            System.out.println("Índice: " + indice + " Valor: " + mapa.get(indice));
        }
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        TreeSet<Pelicula> peliculas4 = new TreeSet<Pelicula>();
        peliculas4.add(new Pelicula("Avatar", "James Cameron", "ciencia ficción", 2.42, 2009, 2));
        peliculas4.add(new Pelicula("Los increibles", "Juan Granizo", "Cómico", 2.10, 2012, 3));
        peliculas4.add(new Pelicula("Intensamente", "Pete Docter", "aventura", 1.42, 2015, 5));


        List<Pelicula>  peliculas = new ArrayList<Pelicula>();
        peliculas.add(new Pelicula("Avatar", "James Cameron", "ciencia ficción", 2.42, 2009, 2));
        peliculas.add(new Pelicula("Los increibles", "Juan Granizo", "Cómico", 2.10, 2012, 3));
        peliculas.add(new Pelicula("Intensamente", "Pete Docter", "aventura", 1.42, 2015, 5));

        Set<Pelicula> peliculas2 = new HashSet<Pelicula>();
        peliculas2.add(new Pelicula("Avatar", "James Cameron", "ciencia ficción", 2.42, 2009, 3));
        peliculas2.add(new Pelicula("Los increibles", "Juan Granizo", "Cómico", 2.10, 2012, 3));
        peliculas2.add(new Pelicula("Intensamente", "Pete Docter", "aventura", 1.42, 2015, 5));

        Map<String, List<Pelicula>> peliculas3 = new HashMap<String, List<Pelicula>>();

        List<Pelicula> cienciaFiccion = new ArrayList<>();
        cienciaFiccion.add(peliculas.get(0));
        List<Pelicula> comico1 = new ArrayList<>();
        comico1.add(peliculas.get(1));
        List<Pelicula> comico2 = new ArrayList<>();
        comico2.add(peliculas.get(2));

        peliculas3.put("Ciencia Ficción", cienciaFiccion);
        peliculas3.put("Comico1", comico1);
        peliculas3.put("Comico2", comico2);

        recorrerTree(peliculas4);
    }
}
