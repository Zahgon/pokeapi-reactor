package skaro.pokeapi.resource.encountercondition;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.encounterconditionvalue.EncounterConditionValue;
import skaro.pokeapi.utils.locale.Localizable;

public class EncounterCondition implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<Name> names;

    private List<NamedApiResource<EncounterConditionValue>> values;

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

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<EncounterConditionValue>> getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(List<NamedApiResource<EncounterConditionValue>> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
