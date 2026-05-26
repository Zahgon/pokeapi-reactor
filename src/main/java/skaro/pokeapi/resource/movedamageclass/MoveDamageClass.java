package skaro.pokeapi.resource.movedamageclass;

import java.util.List;
import skaro.pokeapi.resource.Description;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.move.Move;
import skaro.pokeapi.utils.locale.Localizable;

public class MoveDamageClass implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<Description> descriptions;

    private List<NamedApiResource<Move>> moves;

    private List<Name> names;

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

    public List<Description> getDescriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescriptions(List<Description> descriptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Move>> getMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoves(List<NamedApiResource<Move>> moves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
