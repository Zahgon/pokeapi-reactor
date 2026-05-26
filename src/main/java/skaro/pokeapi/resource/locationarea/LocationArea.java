package skaro.pokeapi.resource.locationarea;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.location.Location;
import skaro.pokeapi.utils.locale.Localizable;

public class LocationArea implements PokeApiResource, Localizable {

    private Integer Id;

    private String name;

    private Integer gameIndex;

    private List<EncounterMethodRate> encoutnerMethodRates;

    private NamedApiResource<Location> location;

    private List<Name> names;

    private List<PokemonEncounter> pokemonEncounters;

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

    public Integer getGameIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndex(Integer gameIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EncounterMethodRate> getEncoutnerMethodRates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEncoutnerMethodRates(List<EncounterMethodRate> encoutnerMethodRates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Location> getLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocation(NamedApiResource<Location> location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonEncounter> getPokemonEncounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonEncounters(List<PokemonEncounter> pokemonEncounters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
