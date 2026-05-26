package skaro.pokeapi.resource.berry;

import java.util.List;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.berryfirmness.BerryFirmness;
import skaro.pokeapi.resource.item.Item;
import skaro.pokeapi.resource.type.Type;

public class Berry implements PokeApiResource {

    private Integer id;

    private String name;

    private Integer growthTime;

    private Integer maxHarvest;

    private Integer naturalGiftPower;

    private Integer size;

    private Integer smoothness;

    private Integer soilDryness;

    private NamedApiResource<BerryFirmness> firmness;

    private List<BerryFlavorMap> flavors;

    private NamedApiResource<Item> item;

    private NamedApiResource<Type> naturalGiftType;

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

    public Integer getGrowthTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGrowthTime(Integer growthTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxHarvest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxHarvest(Integer maxHarvest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getNaturalGiftPower() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNaturalGiftPower(Integer naturalGiftPower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize(Integer size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSmoothness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSmoothness(Integer smoothness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSoilDryness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSoilDryness(Integer soilDryness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<BerryFirmness> getFirmness() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirmness(NamedApiResource<BerryFirmness> firmness) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BerryFlavorMap> getFlavors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlavors(List<BerryFlavorMap> flavors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Item> getItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItem(NamedApiResource<Item> item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Type> getNaturalGiftType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNaturalGiftType(NamedApiResource<Type> naturalGiftType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
