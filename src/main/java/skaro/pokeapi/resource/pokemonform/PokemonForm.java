package skaro.pokeapi.resource.pokemonform;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.pokemon.Pokemon;
import skaro.pokeapi.resource.versiongroup.VersionGroup;
import skaro.pokeapi.utils.locale.Localizable;

public class PokemonForm implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Integer order;

    private Integer formOrder;

    private Boolean isDefault;

    private Boolean isBattleOnly;

    private String formName;

    private NamedApiResource<Pokemon> pokemon;

    private PokemonFormSprites sprites;

    private NamedApiResource<VersionGroup> versionGroup;

    private List<Name> names;

    private List<Name> formNames;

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

    public Integer getFormOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormOrder(Integer formOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsDefault(Boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsBattleOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsBattleOnly(Boolean isBattleOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormName(String formName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Pokemon> getPokemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemon(NamedApiResource<Pokemon> pokemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PokemonFormSprites getSprites() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSprites(PokemonFormSprites sprites) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<VersionGroup> getVersionGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroup(NamedApiResource<VersionGroup> versionGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getFormNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormNames(List<Name> formNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
