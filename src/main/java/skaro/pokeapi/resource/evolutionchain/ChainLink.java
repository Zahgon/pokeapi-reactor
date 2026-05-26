package skaro.pokeapi.resource.evolutionchain;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;

public class ChainLink {

    private Boolean isBaby;

    private NamedApiResource<PokemonSpecies> species;

    private List<EvolutionDetail> evolutionDetails;

    private List<ChainLink> evolvesTo;

    public Boolean getIsBaby() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsBaby(Boolean isBaby) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonSpecies> getSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSpecies(NamedApiResource<PokemonSpecies> species) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<EvolutionDetail> getEvolutionDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvolutionDetails(List<EvolutionDetail> evolutionDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ChainLink> getEvolvesTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvolvesTo(List<ChainLink> evolvesTo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
