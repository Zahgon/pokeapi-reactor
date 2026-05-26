package skaro.pokeapi.resource.encounterconditionvalue;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.encountercondition.EncounterCondition;
import skaro.pokeapi.utils.locale.Localizable;

public class EncounterConditionValue implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private NamedApiResource<EncounterCondition> condition;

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

    public NamedApiResource<EncounterCondition> getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCondition(NamedApiResource<EncounterCondition> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
