package skaro.pokeapi.resource.evolutiontrigger;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;
import skaro.pokeapi.utils.locale.Localizable;

public class EvolutionTrigger implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<Name> names;

    private List<NamedApiResource<PokemonSpecies>> pokemonSpecies;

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

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<PokemonSpecies>> getPokemonSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonSpecies(List<NamedApiResource<PokemonSpecies>> pokemonSpecies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
