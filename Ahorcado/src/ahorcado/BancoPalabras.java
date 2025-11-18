package ahorcado;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BancoPalabras {

    private final List<Palabra> lista = new ArrayList<>();
    private final Random random = new Random();

    public BancoPalabras() {
        cargarPalabras();
    }

    private void cargarPalabras() {


        String[][] animales = {
            {"TIGRE", "Felino grande y rayado"},
            {"ELEFANTE", "Mamífero con trompa"},
            {"CONEJO", "Salta y come zanahorias"},
            {"LEON", "Rey de la selva"},
            {"JIRAFA", "Cuello muy largo"},
            {"HIPOPOTAMO", "Vive en ríos y es muy pesado"},
            {"RINOCERONTE", "Tiene un cuerno grande"},
            {"GORILA", "Primate fuerte"},
            {"MONO", "Le gustan los árboles"},
            {"ZORRO", "Animal astuto"},
            {"LOBO", "Aúlla por las noches"},
            {"OSO", "Enorme y fuerte"},
            {"PANDA", "Blanco y negro"},
            {"KOALA", "Duerme en eucaliptos"},
            {"PERRO", "Mejor amigo del hombre"},
            {"GATO", "Mascota independiente"},
            {"IGUANA", "Reptil verde"},
            {"LAGARTO", "Parecido a la iguana"},
            {"AVESTRUZ", "Ave que no vuela"},
            {"PINGUINO", "Ave que vive en el frío"},
            {"TORTUGA", "Caparazón duro"},
            {"CANGURO", "Salta con su bolsa"},
            {"DELFIN", "Mamífero marino inteligente"},
            {"BALLENA", "Gigante del océano"},
            {"TIBURON", "Depredador marino"},
            {"ZEBRA", "Rayas blancas y negras"},
            {"BISONTE", "Animal grande y peludo"},
            {"ALPACA", "Similar a la llama"},
            {"LLAMA", "Escupe cuando se enoja"},
            {"CABALLO", "Se usa para montar"},
            {"VACA", "Da leche"},
            {"CERDO", "Animal rosado"},
            {"OVEJA", "Da lana"},
            {"CABRA", "Le gusta trepar"},
            {"AGUILA", "Ave rapaz"},
            {"HALCON", "Cazador veloz"},
            {"BUHO", "Ojos grandes y nocturno"},
            {"RATON", "Pequeño roedor"},
            {"ARDILLA", "Guarda nueces"},
            {"MAPACHE", "Tiene antifaz natural"}
        };

        for (String[] x : animales)
            lista.add(new Palabra(x[0], "ANIMALES", x[1]));


        String[][] paises = {
            {"COLOMBIA", "País de Sudamérica"},
            {"PERU", "Tiene Machu Picchu"},
            {"CHILE", "Muy largo y delgado"},
            {"ARGENTINA", "Famosa por el tango"},
            {"BRASIL", "Gigante de Sudamérica"},
            {"ECUADOR", "Cruzado por la línea ecuatorial"},
            {"MEXICO", "Tiene mariachis"},
            {"CANADA", "Muy frío al norte"},
            {"ESTADOSUNIDOS", "Potencia mundial"},
            {"JAPON", "Islas en Asia"},
            {"CHINA", "El país más poblado"},
            {"COREA", "Famoso por el K-pop"},
            {"INDIA", "País muy poblado"},
            {"RUSIA", "Territorio más grande"},
            {"ALEMANIA", "Famosa por su ingeniería"},
            {"FRANCIA", "Tiene la Torre Eiffel"},
            {"ESPAÑA", "Flamenco y paella"},
            {"ITALIA", "Cuna del arte y la pasta"},
            {"PORTUGAL", "Fado y navegación"},
            {"HOLANDA", "Molinos y tulipanes"},
            {"BELGICA", "Famosa por su chocolate"},
            {"SUIZA", "Relojes y montañas"},
            {"NORUEGA", "Tierra de fiordos"},
            {"SUECIA", "País nórdico"},
            {"FINLANDIA", "Muy frío"},
            {"AUSTRALIA", "Canguros y koalas"},
            {"NUEVAZELANDA", "Paisajes de Hobbiton"},
            {"EGIPTO", "Cuna de las pirámides"},
            {"MARRUECOS", "Norte de África"},
            {"TURQUIA", "Puente entre Europa y Asia"},
            {"GRECIA", "Cuna de la filosofía"},
            {"ISRAEL", "Tierra histórica"},
            {"ARABIASAUDITA", "Produce petróleo"},
            {"SUDAN", "Noreste africano"},
            {"NIGERIA", "País africano muy poblado"},
            {"KENIA", "Famosa por safaris"},
            {"SUDafrica", "Tiene al Cabo de Buena Esperanza"},
            {"IRLANDA", "Isla verde"},
            {"ESCOCIA", "Hombres con falda"},
            {"ISLANDIA", "Volcanes y hielo"}
        };

        for (String[] x : paises)
            lista.add(new Palabra(x[0], "PAISES", x[1]));


        String[][] deportes = {
            {"FUTBOL", "Deporte más popular"},
            {"TENIS", "Se usa raqueta"},
            {"BASQUET", "Encestar el balón"},
            {"NATACION", "Moverse en el agua"},
            {"BOXEO", "Deporte de combate"},
            {"KARATE", "Arte marcial japonés"},
            {"TAEKWONDO", "Arte marcial coreano"},
            {"BEISBOL", "Bate y guante"},
            {"FUTBOLSALA", "Fútbol en cancha pequeña"},
            {"RUGBY", "Parecido al fútbol americano"},
            {"VOLEIBOL", "Se juega con red"},
            {"CICLISMO", "Usa bicicleta"},
            {"PATINAJE", "Se usa patines"},
            {"SKATEBOARD", "Se usa una tabla"},
            {"SURF", "Montar olas"},
            {"GOLF", "Hoyo en uno"},
            {"ARQUERIA", "Tiro con arco"},
            {"ESGRIMA", "Combate con espada"},
            {"ATLETISMO", "Correr y saltar"},
            {"TRIATLON", "Tres disciplinas"},
            {"MOTOCICLISMO", "Carreras de motos"},
            {"AUTOMOVILISMO", "Carreras de autos"},
            {"KAYAK", "Remar en río"},
            {"CANOTAJE", "Deporte acuático"},
            {"ESCALADA", "Subir montañas"},
            {"AEROBICOS", "Ejercicio rítmico"},
            {"BALONMANO", "Handball"},
            {"POLO", "Juego a caballo"},
            {"CRICKET", "Deporte inglés"},
            {"HOCKEY", "Sobre hielo o césped"},
            {"JUDO", "Arte marcial japonés"},
            {"SUMO", "Luchadores pesados"},
            {"PINGPONG", "Tenis de mesa"},
            {"BADMINTON", "Raqueta y pluma"},
            {"PARKOUR", "Superar obstáculos"},
            {"BMX", "Bicicletas extremas"},
            {"PARACAIDISMO", "Caer desde lo alto"},
            {"ARTESMARCIALES", "Conjunto de técnicas"},
            {"CAPOEIRA", "Arte marcial brasileño"},
            {"ZUMBA", "Ejercicio con baile"}
        };

        for (String[] x : deportes)
            lista.add(new Palabra(x[0], "DEPORTES", x[1]));


        String[][] objetos = {
            {"LAPIZ", "Sirve para escribir"},
            {"MESA", "Superficie para apoyar"},
            {"SILLA", "Se usa para sentarse"},
            {"TECLADO", "Dispositivo para escribir"},
            {"MOUSE", "Controla el cursor"},
            {"CUADERNO", "Hojas para anotar"},
            {"LIBRO", "Contiene texto"},
            {"CARPETA", "Guarda documentos"},
            {"BOLSO", "Sirve para cargar cosas"},
            {"CELULAR", "Dispositivo portátil"},
            {"LINTERNA", "Da luz"},
            {"RELOJ", "Marca la hora"},
            {"CALCULADORA", "Hace operaciones"},
            {"ESCOBA", "Sirve para barrer"},
            {"HERVIDOR", "Calienta agua"},
            {"CAMA", "Sirve para dormir"},
            {"ALMOHADA", "Soporta la cabeza"},
            {"ESPEJO", "Refleja la imagen"},
            {"BOTELLA", "Contiene líquidos"},
            {"TERMO", "Mantiene calor"},
            {"CARGADOR", "Da energía al celular"},
            {"AUDIFONOS", "Se usan para escuchar"},
            {"SARTEN", "Sirve para freír"},
            {"OLLA", "Sirve para cocinar"},
            {"TENEDOR", "Utensilio para comer"},
            {"CUCHILLO", "Sirve para cortar"},
            {"CUCHARA", "Utensilio para servir"},
            {"JARRA", "Sirve para líquidos"},
            {"TOALLA", "Seca el cuerpo"},
            {"CEPILLO", "Sirve para peinar"},
            {"TELEVISOR", "Muestra imágenes"},
            {"RADIO", "Reproduce sonido"},
            {"CAMARA", "Toma fotos"},
            {"DRON", "Vuela con control"},
            {"LLAVE", "Abre puertas"},
            {"CANDADO", "Cierra con llave"},
            {"CARTERA", "Guarda dinero"},
            {"MONITOR", "Pantalla de PC"},
            {"DISCO", "Almacena datos"},
            {"USB", "Memoria portátil"}
        };

        for (String[] x : objetos)
            lista.add(new Palabra(x[0], "OBJETOS", x[1]));

        String[][] comidas = {
            {"PIZZA", "Plato italiano"},
            {"AREPA", "Comida típica"},
            {"HAMBURGUESA", "Pan con carne"},
            {"HOTDOG", "Pan con salchicha"},
            {"TACOS", "Plato mexicano"},
            {"BURRITO", "Tortilla enrollada"},
            {"PASTA", "Comida italiana"},
            {"LASAGNA", "Capas de pasta"},
            {"ARROZ", "Grano blanco"},
            {"FRIJOL", "Grano café"},
            {"LENTEJAS", "Grano pequeño"},
            {"ENSALADA", "Mezcla de verduras"},
            {"SOPA", "Comida líquida"},
            {"POLLO", "Carne blanca"},
            {"CARNE", "Carne roja"},
            {"CERDO", "Carne rosada"},
            {"HUEVOS", "Comida del desayuno"},
            {"AREQUIPE", "Dulce de leche"},
            {"HELADO", "Postre frío"},
            {"CHOCOLATE", "Dulce café"},
            {"YOGURT", "Producto lácteo"},
            {"QUESO", "Derivado de leche"},
            {"PAN", "Masa horneada"},
            {"TORTA", "Postre horneado"},
            {"MANZANA", "Fruta roja"},
            {"BANANO", "Fruta amarilla"},
            {"NARANJA", "Cítrico"},
            {"SANDIA", "Fruta grande"},
            {"MELON", "Fruta dulce"},
            {"UVAS", "Fruta pequeña"},
            {"FRESA", "Fruta roja"},
            {"TOMATE", "Rojo y jugoso"},
            {"CEBOLLA", "Hace llorar"},
            {"PAPA", "Común en comidas"},
            {"YUCA", "Raíz comestible"},
            {"AGUACATE", "Fruta verde"},
            {"PESCADO", "Animal del mar"},
            {"CAMARON", "Marisco pequeño"},
            {"CALAMAR", "Molusco marino"},
            {"PAELLA", "Arroz español"}
        };

        for (String[] x : comidas)
            lista.add(new Palabra(x[0], "COMIDAS", x[1]));
    }

    public Palabra obtenerPalabraAleatoria() {
        return lista.get(random.nextInt(lista.size()));
    }

    public int tamaño() {
        return lista.size();
    }
}
