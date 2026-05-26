package skaro.pokeapi.cache;

import java.util.function.Supplier;
import reactor.core.publisher.Mono;

public class CacheSpec<T> {

    private String key;

    private Class<T> type;

    private Supplier<Mono<T>> monoSupplier;

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<T> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Supplier<Mono<T>> getMonoSupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CacheSpecBuilder<T> get(Class<T> type, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class CacheSpecBuilder<T> {

        private CacheSpec<T> spec;

        private CacheSpecBuilder() {
        }

        public CacheSpec<T> orCache(Supplier<Mono<T>> monoSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
