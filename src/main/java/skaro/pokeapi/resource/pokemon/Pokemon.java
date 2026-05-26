package skaro.pokeapi.resource.pokemon;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.VersionGameIndex;
import skaro.pokeapi.resource.pokemonform.PokemonForm;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;

public class Pokemon implements PokeApiResource {

    private Integer id;

    private String name;

    private Integer baseExperience;

    private Integer height;

    private Boolean isDefault;

    private Integer order;

    private Integer weight;

    private List<PokemonAbility> abilities;

    private List<NamedApiResource<PokemonForm>> forms;

    private List<VersionGameIndex> gameIndices;

    private List<PokemonHeldItem> heldItems;

    private String locationAreaEncounters;

    private List<PokemonMove> moves;

    private PokemonSprites sprites;

    private NamedApiResource<PokemonSpecies> species;

    private List<PokemonStat> stats;

    private List<PokemonType> types;

    private List<PokemonTypePast> pastTypes;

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

    public Integer getBaseExperience() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseExperience(Integer baseExperience) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeight(Integer height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsDefault(Boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrder(Integer order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWeight(Integer weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonAbility> getAbilities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAbilities(List<PokemonAbility> abilities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<PokemonForm>> getForms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setForms(List<NamedApiResource<PokemonForm>> forms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VersionGameIndex> getGameIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndices(List<VersionGameIndex> gameIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonHeldItem> getHeldItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeldItems(List<PokemonHeldItem> heldItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocationAreaEncounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocationAreaEncounters(String locationAreaEncounters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonMove> getMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoves(List<PokemonMove> moves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PokemonSprites getSprites() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSprites(PokemonSprites sprites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonSpecies> getSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSpecies(NamedApiResource<PokemonSpecies> species) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonStat> getStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStats(List<PokemonStat> stats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonType> getTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTypes(List<PokemonType> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonTypePast> getPastTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPastTypes(List<PokemonTypePast> pastTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
