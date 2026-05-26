package skaro.pokeapi.resource.move;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ContestComboSets {

    private ContestComboDetail normal;

    private ContestComboDetail superb;

    public ContestComboDetail getNormal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNormal(ContestComboDetail normal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("super")
    public ContestComboDetail getSuperb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("super")
    public void setSuperb(ContestComboDetail superb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
