package skaro.pokeapi.resource.itempocket;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.itemcategory.ItemCategory;
import skaro.pokeapi.utils.locale.Localizable;

public class ItemPocket implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<NamedApiResource<ItemCategory>> categories;

    private List<Name> names;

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

    public List<NamedApiResource<ItemCategory>> getCategories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategories(List<NamedApiResource<ItemCategory>> categories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
