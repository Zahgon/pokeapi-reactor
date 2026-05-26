package skaro.pokeapi.resource.ability;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.VerboseEffect;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.utils.locale.Localizable;

public class Ability implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Boolean isMainSeries;

    private NamedApiResource<Generation> generation;

    private List<Name> names;

    private List<VerboseEffect> effectEntries;

    private List<AbilityEffectChange> effectChanges;

    private List<AbilityFlavorText> flavorTextEntries;

    private List<AbilityPokemon> pokemon;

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

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneration(NamedApiResource<Generation> generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VerboseEffect> getEffectEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectEntries(List<VerboseEffect> effectEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AbilityEffectChange> getEffectChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectChanges(List<AbilityEffectChange> effectChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AbilityFlavorText> getFlavorTextEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlavorTextEntries(List<AbilityFlavorText> flavorTextEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AbilityPokemon> getPokemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemon(List<AbilityPokemon> pokemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
