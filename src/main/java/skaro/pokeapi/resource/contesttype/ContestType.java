package skaro.pokeapi.resource.contesttype;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.berryflavor.BerryFlavor;

public class ContestType implements PokeApiResource {

    private Integer id;

    private String name;

    private NamedApiResource<BerryFlavor> berryFlavor;

    private List<ContestName> names;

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

    public NamedApiResource<BerryFlavor> getBerryFlavor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBerryFlavor(NamedApiResource<BerryFlavor> berryFlavor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ContestName> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<ContestName> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
