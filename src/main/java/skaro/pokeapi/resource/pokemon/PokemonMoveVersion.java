package skaro.pokeapi.resource.pokemon;

import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.movelearnmethod.MoveLearnMethod;
import skaro.pokeapi.resource.versiongroup.VersionGroup;

public class PokemonMoveVersion {

    private NamedApiResource<MoveLearnMethod> moveLearnMethod;

    private NamedApiResource<VersionGroup> versionGroup;

    private Integer levelLearnedAt;

    public NamedApiResource<MoveLearnMethod> getMoveLearnMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoveLearnMethod(NamedApiResource<MoveLearnMethod> moveLearnMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<VersionGroup> getVersionGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroup(NamedApiResource<VersionGroup> versionGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getLevelLearnedAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLevelLearnedAt(Integer levelLearnedAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
