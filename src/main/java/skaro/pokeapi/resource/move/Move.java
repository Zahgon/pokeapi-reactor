package skaro.pokeapi.resource.move;

import java.util.List;
import skaro.pokeapi.resource.ApiResource;
import skaro.pokeapi.resource.MachineVersionDetail;
import skaro.pokeapi.resource.Name;
import skaro.pokeapi.resource.NamedApiResource;
import skaro.pokeapi.resource.PokeApiResource;
import skaro.pokeapi.resource.VerboseEffect;
import skaro.pokeapi.resource.ability.AbilityEffectChange;
import skaro.pokeapi.resource.contesteffect.ContestEffect;
import skaro.pokeapi.resource.contesttype.ContestType;
import skaro.pokeapi.resource.generation.Generation;
import skaro.pokeapi.resource.movedamageclass.MoveDamageClass;
import skaro.pokeapi.resource.movetarget.MoveTarget;
import skaro.pokeapi.resource.supercontesteffect.SuperContestEffect;
import skaro.pokeapi.resource.type.Type;
import skaro.pokeapi.utils.locale.Localizable;

public class Move implements PokeApiResource, Localizable {

    private Integer id;

    private String name;

    private Integer accuracy;

    private Integer effectChance;

    private Integer pp;

    private Integer priority;

    private Integer power;

    private ContestComboSets contestCombos;

    private NamedApiResource<ContestType> contestType;

    private ApiResource<ContestEffect> contestEffect;

    private NamedApiResource<MoveDamageClass> damageClass;

    private List<VerboseEffect> effectEntries;

    private List<AbilityEffectChange> effectChanges;

    private List<MoveFlavorText> flavorTextEntries;

    private NamedApiResource<Generation> generation;

    private List<MachineVersionDetail> machines;

    private MoveMetaData meta;

    private List<Name> names;

    private List<PastMoveStatValues> pastValues;

    private List<MoveStatChange> statChanges;

    private ApiResource<SuperContestEffect> superContestEffect;

    private NamedApiResource<MoveTarget> target;

    private NamedApiResource<Type> type;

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

    public Integer getAccuracy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccuracy(Integer accuracy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getEffectChance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectChance(Integer effectChance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPp(Integer pp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPriority(Integer priority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPower() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPower(Integer power) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContestComboSets getContestCombos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContestCombos(ContestComboSets contestCombos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<ContestType> getContestType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContestType(NamedApiResource<ContestType> contestType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ApiResource<ContestEffect> getContestEffect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContestEffect(ApiResource<ContestEffect> contestEffect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<MoveDamageClass> getDamageClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDamageClass(NamedApiResource<MoveDamageClass> damageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<VerboseEffect> getEffectEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectEntries(List<VerboseEffect> effectEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AbilityEffectChange> getEffectChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEffectChanges(List<AbilityEffectChange> effectChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MoveFlavorText> getFlavorTextEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlavorTextEntries(List<MoveFlavorText> flavorTextEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Generation> getGeneration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneration(NamedApiResource<Generation> generation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MachineVersionDetail> getMachines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMachines(List<MachineVersionDetail> machines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MoveMetaData getMeta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMeta(MoveMetaData meta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Name> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNames(List<Name> names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PastMoveStatValues> getPastValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPastValues(List<PastMoveStatValues> pastValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MoveStatChange> getStatChanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatChanges(List<MoveStatChange> statChanges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ApiResource<SuperContestEffect> getSuperContestEffect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuperContestEffect(ApiResource<SuperContestEffect> superContestEffect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<MoveTarget> getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTarget(NamedApiResource<MoveTarget> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamedApiResource<Type> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(NamedApiResource<Type> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
