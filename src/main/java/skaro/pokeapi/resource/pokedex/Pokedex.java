package skaro.pokeapi.resource.pokedex;

import java.util.List;
import skaro.pokeapi.resource.Description;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.region.Region;
import skaro.pokeapi.resource.versiongroup.VersionGroup;
import skaro.pokeapi.utils.locale.Localizable;

public class Pokedex implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Boolean isMainSeries;

    private List<Description> descriptions;

    private List<Name> names;

    private List<PokemonEntry> pokemonEntries;

    private NamedApiResource<Region> region;

    private List<NamedApiResource<VersionGroup>> versionGroups;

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

    public Boolean getIsMainSeries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsMainSeries(Boolean isMainSeries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Description> getDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescriptions(List<Description> descriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonEntry> getPokemonEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonEntries(List<PokemonEntry> pokemonEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Region> getRegion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegion(NamedApiResource<Region> region) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<VersionGroup>> getVersionGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroups(List<NamedApiResource<VersionGroup>> versionGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
