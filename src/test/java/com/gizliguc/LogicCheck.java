package com.gizliguc;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Bukkit'e bağlı olmayan mantığın testleri. JUnit gerektirmez:
 * java -cp out com.gizliguc.LogicCheck
 */
public final class LogicCheck {

    private static int passed = 0;

    private static void check(boolean cond, String name) {
        if (!cond) {
            throw new AssertionError("BAŞARISIZ: " + name);
        }
        passed++;
        System.out.println("  ok  " + name);
    }

    public static void main(String[] args) {
        System.out.println("PowerAssigner");
        List<String> powers = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            powers.add("G" + i);
        }
        boolean allUnique = true;
        boolean allCovered = true;
        boolean varied = false;
        Map<String, String> first = null;
        for (int seed = 0; seed < 500; seed++) {
            List<String> players = new ArrayList<>();
            for (int i = 1; i <= 12; i++) {
                players.add("P" + i);
            }
            Map<String, String> r = PowerAssigner.assign(players, powers, new Random(seed));
            if (new HashSet<>(r.values()).size() != 12) {
                allUnique = false;
            }
            if (r.size() != 12 || !r.keySet().containsAll(players)) {
                allCovered = false;
            }
            if (first == null) {
                first = r;
            } else if (!first.equals(r)) {
                varied = true;
            }
        }
        check(allUnique, "12 oyuncu: her güç yalnızca bir oyuncuya verilir (500 deneme)");
        check(allCovered, "12 oyuncu: herkes bir güç alır");
        check(varied, "dağıtım rastgele (farklı sonuçlar çıkıyor)");

        List<String> few = List.of("A", "B", "C");
        Map<String, String> r3 = PowerAssigner.assign(few, powers, new Random(1));
        check(r3.size() == 3 && new HashSet<>(r3.values()).size() == 3, "3 oyuncu: 3 farklı güç");

        List<String> tooMany = new ArrayList<>();
        for (int i = 1; i <= 13; i++) {
            tooMany.add("P" + i);
        }
        boolean threw = false;
        try {
            PowerAssigner.assign(tooMany, powers, new Random());
        } catch (IllegalArgumentException ex) {
            threw = true;
        }
        check(threw, "13 oyuncu: dağıtım reddedilir");

        // Her güç her oyuncuya gelebilir mi (adil dağılım)?
        Map<String, Set<String>> seen = new java.util.HashMap<>();
        for (int seed = 0; seed < 3000; seed++) {
            Map<String, String> r = PowerAssigner.assign(List.of("X", "Y", "Z"), powers, new Random(seed));
            r.forEach((k, v) -> seen.computeIfAbsent(k, kk -> new HashSet<>()).add(v));
        }
        check(seen.get("X").size() == 12 && seen.get("Y").size() == 12 && seen.get("Z").size() == 12,
                "her oyuncu 12 gücün hepsini alabilir (adil dağılım)");

        System.out.println("TimedHistory (Zaman Sıçraması)");
        TimedHistory<Integer> h = new TimedHistory<>(8000);
        for (int i = 0; i <= 40; i++) {      // 0,25 sn aralıkla 10 sn
            h.add(i * 250L, i);
        }
        Integer back5 = h.find(10_000L, 5000L);
        check(back5 != null && back5 == 20, "10. saniyede tam 5 sn önceki örnek (t=5000) bulunur");
        long age = 10_000L - back5 * 250L;
        check(age >= 5000 && age < 5250, "bulunan örneğin yaşı 5,00-5,25 sn arası (" + age + " ms)");

        TimedHistory<Integer> young = new TimedHistory<>(8000);
        for (int i = 0; i <= 12; i++) {      // sadece 3 sn geçmiş
            young.add(i * 250L, i);
        }
        check(young.find(3000L, 5000L) == null, "geçmiş 5 sn'den kısaysa sıçrama yapılmaz (null)");

        TimedHistory<Integer> pruned = new TimedHistory<>(8000);
        for (int i = 0; i <= 200; i++) {
            pruned.add(i * 250L, i);
        }
        check(pruned.size() <= 34, "eski kayıtlar silinir, bellek şişmez (size=" + pruned.size() + ")");
        pruned.clear();
        check(pruned.find(60_000L, 5000L) == null, "ölünce geçmiş temizlenir");

        System.out.println("Cooldowns");
        Cooldowns cd = new Cooldowns();
        cd.set("a:0", 1000L, 8000L);
        check(cd.left("a:0", 1000L) == 8000L, "bekleme başlangıcı 8 sn");
        check(cd.left("a:0", 5000L) == 4000L, "4 sn sonra 4 sn kalır");
        check(cd.left("a:0", 9000L) == 0L, "süre bitince 0");
        check(cd.left("a:1", 1000L) == 0L, "yetenekler birbirinden bağımsız");
        cd.set("b:0", 0L, 1000L);
        cd.clear();
        check(cd.left("b:0", 0L) == 0L, "clear tüm beklemeleri siler");

        System.out.println("\nTÜM TESTLER GEÇTİ (" + passed + " kontrol)");
    }
}
