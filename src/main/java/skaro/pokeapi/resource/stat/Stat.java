package skaro.pokeapi.resource.stat;

import java.util.List;
import skaro.pokeapi.resource.ApiResource;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.characteristic.Characteristic;
import skaro.pokeapi.resource.movedamageclass.MoveDamageClass;
import skaro.pokeapi.utils.locale.Localizable;

public class Stat implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Integer gameIndex;

    private Boolean isBattleOnly;

    private MoveStatAffectSets affectingMoves;

    private NatureStatAffectSets affectingNatures;

    private List<ApiResource<Characteristic>> characteristics;

    private NamedApiResource<MoveDamageClass> moveDamageClass;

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

    public Integer getGameIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGameIndex(Integer gameIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsBattleOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsBattleOnly(Boolean isBattleOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MoveStatAffectSets getAffectingMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAffectingMoves(MoveStatAffectSets affectingMoves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NatureStatAffectSets getAffectingNatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAffectingNatures(NatureStatAffectSets affectingNatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ApiResource<Characteristic>> getCharacteristics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCharacteristics(List<ApiResource<Characteristic>> characteristics) {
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
}
