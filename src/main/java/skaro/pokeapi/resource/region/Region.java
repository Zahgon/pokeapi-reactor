package skaro.pokeapi.resource.region;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.resource.location.Location;
import skaro.pokeapi.resource.pokedex.Pokedex;
import skaro.pokeapi.resource.versiongroup.VersionGroup;
import skaro.pokeapi.utils.locale.Localizable;

public class Region implements PokeApiResource, Localizable {

    private Integer id;

    private List<NamedApiResource<Location>> locations;

    private String name;

    private List<Name> names;

    private NamedApiResource<Generation> mainGeneration;

    private List<NamedApiResource<Pokedex>> pokedexes;

    private List<NamedApiResource<VersionGroup>> versionGroups;

    public Integer getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(Integer id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Location>> getLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocations(List<NamedApiResource<Location>> locations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getMainGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMainGeneration(NamedApiResource<Generation> mainGeneration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Pokedex>> getPokedexes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokedexes(List<NamedApiResource<Pokedex>> pokedexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<VersionGroup>> getVersionGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroups(List<NamedApiResource<VersionGroup>> versionGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
