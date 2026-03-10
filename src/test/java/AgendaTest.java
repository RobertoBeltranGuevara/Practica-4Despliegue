import static org.junit.Assert.*;
import org.junit.Test;

public class AgendaTest {
    @Test
    public void testAgregarTarea() {
        Agenda miAgenda = new Agenda();
        miAgenda.agregarTarea("Estudiar GitHub Actions");
        assertEquals(1, miAgenda.listarTareas().size());
        assertEquals("Estudiar GitHub Actions", miAgenda.listarTareas().get(0));
    }
}