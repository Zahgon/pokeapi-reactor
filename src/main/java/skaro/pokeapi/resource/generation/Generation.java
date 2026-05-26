package skaro.pokeapi.resource.generation;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.ability.Ability;
import skaro.pokeapi.resource.move.Move;
import skaro.pokeapi.resource.pokemonspecies.PokemonSpecies;
import skaro.pokeapi.resource.type.Type;
import skaro.pokeapi.resource.versiongroup.VersionGroup;
import skaro.pokeapi.utils.locale.Localizable;

public class Generation implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<NamedApiResource<Ability>> abilities;

    private List<Name> names;

    private List<NamedApiResource<Move>> moves;

    private List<NamedApiResource<PokemonSpecies>> pokemonSpecies;

    private List<NamedApiResource<Type>> types;

    private List<NamedApiResource<VersionGroup>> versionGroups;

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

    public List<NamedApiResource<Ability>> getAbilities() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAbilities(List<NamedApiResource<Ability>> abilities) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Move>> getMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoves(List<NamedApiResource<Move>> moves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<PokemonSpecies>> getPokemonSpecies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemonSpecies(List<NamedApiResource<PokemonSpecies>> pokemonSpecies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Type>> getTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTypes(List<NamedApiResource<Type>> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<VersionGroup>> getVersionGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroups(List<NamedApiResource<VersionGroup>> versionGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
