package ex1;

public class Battle {
    private Team teamA;
    private Team teamB;

    public Battle(Team a, Team b) {
        this.teamA = a;
        this.teamB = b;
    }

    public void start() {
        System.out.println("Battle starts between " + teamA.teamName + " vs " + teamB.teamName);
        int turn = 1;
        while (!teamA.isDefeated() && !teamB.isDefeated()) {
            System.out.println("=== Turn " + turn + " ===");
            takeTurn(teamA, teamB);
            if (teamB.isDefeated()) break;
            takeTurn(teamB, teamA);
            turn++;
        }
        if (teamA.isDefeated()) {
            System.out.println("Team " + teamB.teamName + " wins!");
        } else {
            System.out.println("Team " + teamA.teamName + " wins!");
        }
    }

    private void takeTurn(Team acting, Team defending) {
        for (GameCharacter gc : acting.getAliveMembers()) {
            if (!defending.getAliveMembers().isEmpty()) {
                GameCharacter target = defending.getAliveMembers().get(0);
                java.util.Optional<Ability> opt = gc.abilities.stream()
                        .filter(Ability::isReady)
                        .findFirst();
                if (opt.isPresent()) {
                    gc.useAbility(opt.get(), target);
                } else {
                    gc.performBasicAttack(target);
                }
            }
        }
        for (GameCharacter gc : acting.getAliveMembers()) gc.endTurn();
    }
}
