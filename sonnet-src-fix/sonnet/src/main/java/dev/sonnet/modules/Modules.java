package dev.sonnet.modules;

import java.util.List;

public final class Modules {
    public static final BaseFinder BASE_FINDER = new BaseFinder();
    public static final SeedEsp SEED_ESP = new SeedEsp();
    public static final List<Module> ALL = List.of(BASE_FINDER, SEED_ESP);
}
