package skaro.pokeapi.resource.version;

import java.util.List;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.versiongroup.VersionGroup;
import skaro.pokeapi.utils.locale.Localizable;

public class Version implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private List<Name> names;

    private NamedApiResource<VersionGroup> versionGroup;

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

    public NamedApiResource<VersionGroup> getVersionGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersionGroup(NamedApiResource<VersionGroup> versionGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
