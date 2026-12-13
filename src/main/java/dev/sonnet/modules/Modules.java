package dev.sonnet.modules;

import java.util.List;

public final class Modules {
    public static final BaseFinder BASE_FINDER = new BaseFinder();
    public static final SeedEsp SEED_ESP = new SeedEsp();
    public static final OreEsp ORE_ESP = new OreEsp();
    public static final EntityEsp ENTITY_ESP = new EntityEsp();
    public static final Flight FLIGHT = new Flight();
    public static final KillAura KILL_AURA = new KillAura();
    public static final Sprint SPRINT = new Sprint();
    public static final Dupe DUPE = new Dupe();
    public static final Info INFO = new Info();
    public static final List<Module> ALL = List.of(BASE_FINDER, SEED_ESP, ORE_ESP, ENTITY_ESP, FLIGHT, KILL_AURA, SPRINT, DUPE, INFO);
}
