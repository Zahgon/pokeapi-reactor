package skaro.pokeapi.resource.gender;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;

public class Gender {

    private Integer id;

    private String name;

    private List<PokemonSpeciesGender> pokemonSpeciesDetails;

    private List<NamedApiResource<PokemonSpecies>> requiredForEvolution;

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

    public List<PokemonSpeciesGender> getPokemonSpeciesDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonSpeciesDetails(List<PokemonSpeciesGender> pokemonSpeciesDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<PokemonSpecies>> getRequiredForEvolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequiredForEvolution(List<NamedApiResource<PokemonSpecies>> requiredForEvolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
