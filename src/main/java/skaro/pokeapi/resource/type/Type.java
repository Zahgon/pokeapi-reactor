package skaro.pokeapi.resource.type;

import java.util.List;
import skaro.pokeapi.resource.GenerationGameIndex;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.resource.move.Move;
import skaro.pokeapi.resource.movedamageclass.MoveDamageClass;
import skaro.pokeapi.utils.locale.Localizable;

public class Type implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private TypeRelations damageRelations;

    private List<TypeRelationsPast> pastDamageRelations;

    private List<GenerationGameIndex> gameIndices;

    private NamedApiResource<Generation> generation;

    private NamedApiResource<MoveDamageClass> moveDamageClass;

    private List<Name> names;

    private List<TypePokemon> pokemon;

    private List<NamedApiResource<Move>> moves;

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

    public TypeRelations getDamageRelations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDamageRelations(TypeRelations damageRelations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeRelationsPast> getPastDamageRelations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPastDamageRelations(List<TypeRelationsPast> pastDamageRelations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenerationGameIndex> getGameIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndices(List<GenerationGameIndex> gameIndices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneration(NamedApiResource<Generation> generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<MoveDamageClass> getMoveDamageClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoveDamageClass(NamedApiResource<MoveDamageClass> moveDamageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypePokemon> getPokemon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokemon(List<TypePokemon> pokemon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Move>> getMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoves(List<NamedApiResource<Move>> moves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
