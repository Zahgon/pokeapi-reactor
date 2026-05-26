package skaro.pokeapi.resource;

import java.util.List;
import skaro.pokeapi.resource.encounterconditionvalue.EncounterConditionValue;
import skaro.pokeapi.resource.encountermethod.EncounterMethod;

public class Encounter {

    private Integer minLevel;

    private Integer maxLevel;

    private List<NamedApiResource<EncounterConditionValue>> conditionValues;

    private Integer chance;

    private NamedApiResource<EncounterMethod> method;

    public Integer getMinLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinLevel(Integer minLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxLevel(Integer maxLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<EncounterConditionValue>> getConditionValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConditionValues(List<NamedApiResource<EncounterConditionValue>> conditionValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getChance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChance(Integer chance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<EncounterMethod> getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethod(NamedApiResource<EncounterMethod> method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
