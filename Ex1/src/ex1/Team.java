package ex1;

import java.util.*;

public class Team {
    String teamName;
    List<GameCharacter> members;

    public Team(String teamName) {
        this.teamName = teamName;
        this.members = new ArrayList<>();
    }

    public void addMember(GameCharacter gc) { members.add(gc); }
    public void removeMember(GameCharacter gc) { members.remove(gc); }
    public List<GameCharacter> getAliveMembers() {
        List<GameCharacter> alive = new ArrayList<>();
        for (GameCharacter gc : members) if (gc.isAlive()) alive.add(gc);
        return alive;
    }
    public boolean isDefeated() { return getAliveMembers().isEmpty(); }
    public void showStatus() {
        System.out.println("Team " + teamName + " status:");
        for (GameCharacter gc : members) System.out.println("  " + gc);
    }
}
