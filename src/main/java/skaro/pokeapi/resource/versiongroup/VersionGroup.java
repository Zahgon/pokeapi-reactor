package skaro.pokeapi.resource.versiongroup;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.resource.movelearnmethod.MoveLearnMethod;
import skaro.pokeapi.resource.pokedex.Pokedex;
import skaro.pokeapi.resource.region.Region;
import skaro.pokeapi.resource.version.Version;

public class VersionGroup implements PokeApiResource {

    private Integer id;

    private String name;

    private Integer order;

    private NamedApiResource<Generation> generation;

    private List<NamedApiResource<MoveLearnMethod>> moveLearnMethods;

    private List<NamedApiResource<Pokedex>> pokedexes;

    private List<NamedApiResource<Region>> regions;

    private List<NamedApiResource<Version>> versions;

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

    public Integer getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOrder(Integer order) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneration(NamedApiResource<Generation> generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<MoveLearnMethod>> getMoveLearnMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMoveLearnMethods(List<NamedApiResource<MoveLearnMethod>> moveLearnMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Pokedex>> getPokedexes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPokedexes(List<NamedApiResource<Pokedex>> pokedexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Region>> getRegions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegions(List<NamedApiResource<Region>> regions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NamedApiResource<Version>> getVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersions(List<NamedApiResource<Version>> versions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
