import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PlantillaEmail implements Prototipo{
    private String email;
    private String asunto;
    private String cuerpo;
    private LocalDate fecha;
    private List<String> destinatarios;
    private List<String> etiquetas;

    public PlantillaEmail(String email, String asunto, String cuerpo,  List<String> destinatarios, List<String> etiquetas) {
        this.email = email;
        this.asunto = asunto;
        this.cuerpo = cuerpo;
        this.destinatarios = destinatarios;
        this.etiquetas = etiquetas;
        this.fecha= LocalDate.now();
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public void setCuerpo(String cuerpo) {
        this.cuerpo = cuerpo;
    }

    public void añadirDestinatario(String destinatario) {
        this.destinatarios.add(destinatario);
    }

    @Override
    public Prototipo clonar() {
        return new PlantillaEmail(
                this.email,
                this.asunto,
                this.cuerpo,
                new ArrayList<>(this.destinatarios),
                new ArrayList<>(this.etiquetas)
        );
    }

    public void toStringDestinatarios() {
        destinatarios.forEach(e -> System.out.println("  -  "+ e));
    }
}
