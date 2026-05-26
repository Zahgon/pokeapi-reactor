package skaro.pokeapi.resource.growthrate;

import java.util.List;
import skaro.pokeapi.resource.Description;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;

public class GrowthRate implements PokeApiResource {

    private Integer id;

    private String name;

    private String formula;

    private List<Description> descriptions;

    private List<GrowthRateExperienceLevel> levels;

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

    public String getFormula() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormula(String formula) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Description> getDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescriptions(List<Description> descriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GrowthRateExperienceLevel> getLevels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevels(List<GrowthRateExperienceLevel> levels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<PokemonSpecies>> getPokemonSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonSpecies(List<NamedApiResource<PokemonSpecies>> pokemonSpecies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
