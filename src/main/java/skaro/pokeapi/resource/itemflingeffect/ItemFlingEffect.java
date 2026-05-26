package skaro.pokeapi.resource.itemflingeffect;

import java.util.List;
import skaro.pokeapi.resource.Effect;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.item.Item;

public class ItemFlingEffect implements PokeApiResource {

    private Integer id;

    private String name;

    private List<Effect> effectEntries;

    private List<NamedApiResource<Item>> items;

    public Integer getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(Integer id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Effect> getEffectEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectEntries(List<Effect> effectEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Item>> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItems(List<NamedApiResource<Item>> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
