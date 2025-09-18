import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements Prototype {
    protected String name;
    protected int attack;
    protected int defense;
    protected List<String> abilities;

    public Unit(String name, int attack, int defense, List<String> abilities) {
        this.name = name;
        this.attack = attack;
        this.defense = defense;
        this.abilities = abilities;
    }

    public Unit(Unit source) {
        this.name = source.name;
        this.attack = source.attack;
        this.defense = source.defense;
        this.abilities = new ArrayList<>(source.abilities);
    }

    @Override
    public abstract Unit clone();

    public List<String> getAbilities() {
        return abilities;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("------------------------------------------\n");
        sb.append(String.format(" unidade: %s [%s]\n", this.name, this.getClass().getSimpleName()));
        sb.append("------------------------------------------\n");
        sb.append(String.format(" > status | ataque: %-5d | defesa: %d\n", this.attack, this.defense));
        sb.append(" > habilidades:\n");

        if (abilities.isEmpty()) {
            sb.append("   - nenhuma\n");
        } else {
            for (String ability : abilities) {
                sb.append(String.format("   - %s\n", ability));
            }
        }
        sb.append("------------------------------------------");

        return sb.toString();
    }
}