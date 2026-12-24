package example;

import mindustry.content.*;
import mindustry.mod.*;

public class ExampleJavaMod extends Mod {

    public ExampleJavaMod() {
    }

    @Override
    public void loadContent() {
        // 1. Tu nave inicial construye y mina a velocidad extrema
        UnitTypes.alpha.buildSpeed = 50f;
        UnitTypes.alpha.mineSpeed = 100f;
        UnitTypes.alpha.mineTier = 10;
        UnitTypes.alpha.health = 50000f;

        // 2. El taladro básico mina cualquier mineral súper rápido
        Blocks.mechanicalDrill.tier = 10;
        Blocks.mechanicalDrill.drillTime = 5f;
        Blocks.mechanicalDrill.itemCapacity = 15000;

        // 3. La torreta Duo dispara a todo el mapa sin parar
        Blocks.duo.reload = 2f;
        Blocks.duo.range = 600f;
        Blocks.duo.health = 15000;
    }
}
