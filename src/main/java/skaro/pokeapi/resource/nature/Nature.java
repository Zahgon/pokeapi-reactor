package skaro.pokeapi.resource.nature;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.berryflavor.BerryFlavor;
import skaro.pokeapi.resource.stat.Stat;
import skaro.pokeapi.utils.locale.Localizable;

public class Nature implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private NamedApiResource<Stat> decreasedStat;

    private NamedApiResource<Stat> increasedStat;

    private NamedApiResource<BerryFlavor> hatesFlavor;

    private NamedApiResource<BerryFlavor> likesFlavor;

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

    public NamedApiResource<Stat> getDecreasedStat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDecreasedStat(NamedApiResource<Stat> decreasedStat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Stat> getIncreasedStat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncreasedStat(NamedApiResource<Stat> increasedStat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<BerryFlavor> getHatesFlavor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHatesFlavor(NamedApiResource<BerryFlavor> hatesFlavor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<BerryFlavor> getLikesFlavor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLikesFlavor(NamedApiResource<BerryFlavor> likesFlavor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
