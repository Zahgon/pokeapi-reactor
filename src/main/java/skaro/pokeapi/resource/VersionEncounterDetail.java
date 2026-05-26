package skaro.pokeapi.resource;

import java.util.List;
import skaro.pokeapi.resource.version.Version;

public class VersionEncounterDetail {

    private NamedApiResource<Version> version;

    private Integer maxChance;

    private List<Encounter> encounterDetails;

    public NamedApiResource<Version> getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(NamedApiResource<Version> version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxChance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxChance(Integer maxChance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Encounter> getEncounterDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEncounterDetails(List<Encounter> encounterDetails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
