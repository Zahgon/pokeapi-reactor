package skaro.pokeapi.resource.pokemonspecies;

import java.util.List;
import skaro.pokeapi.resource.ApiResource;
import skaro.pokeapi.resource.Description;
import skaro.pokeapi.resource.FlavorText;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.egggroup.EggGroup;
import skaro.pokeapi.resource.evolutionchain.EvolutionChain;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.resource.growthrate.GrowthRate;
import skaro.pokeapi.resource.pokemoncolor.PokemonColor;
import skaro.pokeapi.resource.pokemonhabitat.PokemonHabitat;
import skaro.pokeapi.resource.pokemonshape.PokemonShape;
import skaro.pokeapi.utils.locale.Localizable;

public class PokemonSpecies implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Integer order;

    private Integer genderRate;

    private Integer captureRate;

    private Integer baseHappiness;

    private Boolean isBaby;

    private Boolean isLegendary;

    private Boolean isMythical;

    private Integer hatchCounter;

    private Boolean hasGenderDifferences;

    private Boolean formsSwitchable;

    private NamedApiResource<GrowthRate> growthRate;

    private List<PokemonSpeciesDexEntry> pokedexNumbers;

    private List<NamedApiResource<EggGroup>> eggGroups;

    private NamedApiResource<PokemonColor> color;

    private NamedApiResource<PokemonShape> shape;

    private NamedApiResource<PokemonSpecies> evolvesFromSpecies;

    private ApiResource<EvolutionChain> evolutionChain;

    private NamedApiResource<PokemonHabitat> habitat;

    private NamedApiResource<Generation> generation;

    private List<Name> names;

    private List<FlavorText> flavorTextEntries;

    private List<Description> formDescriptions;

    private List<Genus> genera;

    private List<PokemonSpeciesVariety> varieties;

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

    public Integer getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrder(Integer order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getGenderRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGenderRate(Integer genderRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getCaptureRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCaptureRate(Integer captureRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getBaseHappiness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseHappiness(Integer baseHappiness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsBaby() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsBaby(Boolean isBaby) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsLegendary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsLegendary(Boolean isLegendary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsMythical() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsMythical(Boolean isMythical) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getHatchCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHatchCounter(Integer hatchCounter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getHasGenderDifferences() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasGenderDifferences(Boolean hasGenderDifferences) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getFormsSwitchable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormsSwitchable(Boolean formsSwitchable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<GrowthRate> getGrowthRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGrowthRate(NamedApiResource<GrowthRate> growthRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonSpeciesDexEntry> getPokedexNumbers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokedexNumbers(List<PokemonSpeciesDexEntry> pokedexNumbers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<EggGroup>> getEggGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEggGroups(List<NamedApiResource<EggGroup>> eggGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonColor> getColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColor(NamedApiResource<PokemonColor> color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonShape> getShape() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShape(NamedApiResource<PokemonShape> shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonSpecies> getEvolvesFromSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvolvesFromSpecies(NamedApiResource<PokemonSpecies> evolvesFromSpecies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ApiResource<EvolutionChain> getEvolutionChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEvolutionChain(ApiResource<EvolutionChain> evolutionChain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<PokemonHabitat> getHabitat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHabitat(NamedApiResource<PokemonHabitat> habitat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneration(NamedApiResource<Generation> generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FlavorText> getFlavorTextEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlavorTextEntries(List<FlavorText> flavorTextEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Description> getFormDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormDescriptions(List<Description> formDescriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Genus> getGenera() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGenera(List<Genus> genera) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PokemonSpeciesVariety> getVarieties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVarieties(List<PokemonSpeciesVariety> varieties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
