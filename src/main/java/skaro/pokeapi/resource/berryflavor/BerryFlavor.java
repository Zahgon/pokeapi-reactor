package skaro.pokeapi.resource.berryflavor;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.contesttype.ContestType;
import skaro.pokeapi.utils.locale.Localizable;

public class BerryFlavor implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<FlavorBerryMap> barries;

    private NamedApiResource<ContestType> contestType;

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

    public List<FlavorBerryMap> getBarries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBarries(List<FlavorBerryMap> barries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<ContestType> getContestType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContestType(NamedApiResource<ContestType> contestType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
