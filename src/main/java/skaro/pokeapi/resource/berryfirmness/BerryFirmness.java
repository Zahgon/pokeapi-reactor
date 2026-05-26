package skaro.pokeapi.resource.berryfirmness;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.berry.Berry;
import skaro.pokeapi.utils.locale.Localizable;

public class BerryFirmness implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<NamedApiResource<Berry>> berries;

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

    public List<NamedApiResource<Berry>> getBerries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBerries(List<NamedApiResource<Berry>> berries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
