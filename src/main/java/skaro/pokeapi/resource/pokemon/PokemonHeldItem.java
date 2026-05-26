package skaro.pokeapi.resource.pokemon;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.item.Item;

public class PokemonHeldItem {

    private NamedApiResource<Item> item;

    private List<PokemonHeldItemVersion> versionDetails;

    public NamedApiResource<Item> getItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItem(NamedApiResource<Item> item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonHeldItemVersion> getVersionDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionDetails(List<PokemonHeldItemVersion> versionDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
