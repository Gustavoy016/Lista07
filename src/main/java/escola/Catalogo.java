package escola;

import java.util.Map;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class Catalogo {
    private final Map<Integer, String> produtos = Map.of(1, "Caderno", 2, "Caneta");

    @Cacheable(value = "produtos", unless = "#result == null")
    public String buscarProduto(int id) {
        return produtos.get(id);
    }
}
