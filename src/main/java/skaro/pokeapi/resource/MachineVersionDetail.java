package skaro.pokeapi.resource;

import skaro.pokeapi.resource.machine.Machine;
import skaro.pokeapi.resource.versiongroup.VersionGroup;

public class MachineVersionDetail {

    private ApiResource<Machine> machine;

    private NamedApiResource<VersionGroup> versionGroup;

    public ApiResource<Machine> getMachine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMachine(ApiResource<Machine> machine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<VersionGroup> getVersionGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroup(NamedApiResource<VersionGroup> versionGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
