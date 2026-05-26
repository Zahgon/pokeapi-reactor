package skaro.pokeapi.client;

import java.util.List;
import java.util.function.Supplier;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import skaro.pokeapi.query.PageQuery;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.NamedApiResourceList;
import skaro.pokeapi.resource.PokeApiResource;

public class ReactiveNonCachingPokeApiClient implements PokeApiClient {

    private PokeApiEntityFactory entityFactory;

    public ReactiveNonCachingPokeApiClient(PokeApiEntityFactory entityFactory) {
        this.entityFactory = entityFactory;
    }

    @Override
    public <T extends PokeApiResource> Mono<NamedApiResourceList<T>> getResource(Class<T> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends PokeApiResource> Mono<T> getResource(Class<T> cls, String idOrName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends PokeApiResource> Mono<NamedApiResourceList<T>> getResource(Class<T> cls, PageQuery query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends PokeApiResource> Mono<T> followResource(Supplier<NamedApiResource<T>> resourceSupplier, Class<T> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends PokeApiResource> Flux<T> followResources(Supplier<List<NamedApiResource<T>>> resourcesSupplier, Class<T> cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
