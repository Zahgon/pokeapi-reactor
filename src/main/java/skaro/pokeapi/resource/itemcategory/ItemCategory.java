package skaro.pokeapi.resource.itemcategory;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.item.Item;
import skaro.pokeapi.resource.itempocket.ItemPocket;
import skaro.pokeapi.utils.locale.Localizable;

public class ItemCategory implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<NamedApiResource<Item>> items;

    private List<Name> names;

    private NamedApiResource<ItemPocket> pocket;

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

    public NamedApiResource<ItemPocket> getPocket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPocket(NamedApiResource<ItemPocket> pocket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
