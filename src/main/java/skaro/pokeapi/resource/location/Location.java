package skaro.pokeapi.resource.location;

import java.util.List;
import skaro.pokeapi.resource.GenerationGameIndex;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.locationarea.LocationArea;
import skaro.pokeapi.resource.region.Region;
import skaro.pokeapi.utils.locale.Localizable;

public class Location implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private NamedApiResource<Region> region;

    private List<Name> names;

    private List<GenerationGameIndex> gameIndices;

    private List<NamedApiResource<LocationArea>> areas;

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

    public NamedApiResource<Region> getRegion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegion(NamedApiResource<Region> region) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenerationGameIndex> getGameIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndices(List<GenerationGameIndex> gameIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<LocationArea>> getAreas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAreas(List<NamedApiResource<LocationArea>> areas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
