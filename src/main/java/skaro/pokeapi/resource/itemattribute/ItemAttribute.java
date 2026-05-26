package skaro.pokeapi.resource.itemattribute;

import java.util.List;
import skaro.pokeapi.resource.Description;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.item.Item;
import skaro.pokeapi.utils.locale.Localizable;

public class ItemAttribute implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<NamedApiResource<Item>> items;

    private List<Name> names;

    private List<Description> descriptions;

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

    public List<NamedApiResource<Item>> getItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItems(List<NamedApiResource<Item>> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Description> getDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescriptions(List<Description> descriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
