import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        RegistroPlantillas reg = new RegistroPlantillas();

        ArrayList<String> listaDestinatarios= new ArrayList<>();
        listaDestinatarios.add("Luis");
        listaDestinatarios.add("Miguel");
        listaDestinatarios.add("Natase");
        listaDestinatarios.add("David");
        ArrayList<String> listaEtiquetas= new ArrayList<>();
        listaEtiquetas.add("#HacerDeporte");
        listaEtiquetas.add("#Tareas");
        listaEtiquetas.add("#Estudiar");
        listaEtiquetas.add("#Trabajar");

        PlantillaEmail plantillaEmail= new PlantillaEmail(
                "email@gmail.com",
                "Vida diaria",
                "Cosas que debes hacer todos los dias",
                listaDestinatarios,
                listaEtiquetas
                );

        reg.registrar("plantillaEmail123",plantillaEmail);

        PlantillaEmail clonEmail= (PlantillaEmail) reg.obtener("plantillaEmail123");
        clonEmail.añadirDestinatario("Juan");

        System.out.println("Lista destinatarios original:");
        plantillaEmail.toStringDestinatarios();
        System.out.println();
        System.out.println("Lista destinatarios clonado:");
        clonEmail.toStringDestinatarios();

    }
}
