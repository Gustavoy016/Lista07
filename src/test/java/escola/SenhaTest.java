package escola;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SenhaTest {
    @Test
    void verificaSenha() {
        var codificador = new Seguranca().codificador();
        String hash = codificador.encode("exemplo");
        assertTrue(codificador.matches("exemplo", hash));
        assertFalse(codificador.matches("outra", hash));
    }
}
