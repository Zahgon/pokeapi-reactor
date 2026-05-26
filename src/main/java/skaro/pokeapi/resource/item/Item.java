package skaro.pokeapi.resource.item;

import java.util.List;
import skaro.pokeapi.resource.ApiResource;
import skaro.pokeapi.resource.GenerationGameIndex;
import skaro.pokeapi.resource.MachineVersionDetail;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.VerboseEffect;
import skaro.pokeapi.resource.VersionGroupFlavorText;
import skaro.pokeapi.resource.evolutionchain.EvolutionChain;
import skaro.pokeapi.resource.itemattribute.ItemAttribute;
import skaro.pokeapi.resource.itemcategory.ItemCategory;
import skaro.pokeapi.resource.itemflingeffect.ItemFlingEffect;
import skaro.pokeapi.utils.locale.Localizable;

public class Item implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Integer cost;

    private Integer flingPower;

    private NamedApiResource<ItemFlingEffect> flingEffect;

    private List<NamedApiResource<ItemAttribute>> attributes;

    private List<NamedApiResource<ItemCategory>> category;

    private List<VerboseEffect> effectEntries;

    private List<VersionGroupFlavorText> flavorTextEntries;

    private List<GenerationGameIndex> gameIndices;

    private List<Name> names;

    private ItemSprites sprites;

    private List<ItemHolderPokemon> heldByPokemon;

    private ApiResource<EvolutionChain> babyTriggerFor;

    private List<MachineVersionDetail> machines;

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

    public Integer getCost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCost(Integer cost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getFlingPower() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlingPower(Integer flingPower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<ItemFlingEffect> getFlingEffect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlingEffect(NamedApiResource<ItemFlingEffect> flingEffect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<ItemAttribute>> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttributes(List<NamedApiResource<ItemAttribute>> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<ItemCategory>> getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCategory(List<NamedApiResource<ItemCategory>> category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VerboseEffect> getEffectEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectEntries(List<VerboseEffect> effectEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VersionGroupFlavorText> getFlavorTextEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlavorTextEntries(List<VersionGroupFlavorText> flavorTextEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenerationGameIndex> getGameIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndices(List<GenerationGameIndex> gameIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ItemSprites getSprites() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSprites(ItemSprites sprites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ItemHolderPokemon> getHeldByPokemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeldByPokemon(List<ItemHolderPokemon> heldByPokemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ApiResource<EvolutionChain> getBabyTriggerFor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBabyTriggerFor(ApiResource<EvolutionChain> babyTriggerFor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MachineVersionDetail> getMachines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMachines(List<MachineVersionDetail> machines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
