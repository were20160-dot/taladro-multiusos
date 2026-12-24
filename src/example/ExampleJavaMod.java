package example;

import mindustry.content.*;
import mindustry.mod.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.production.*;

public class ExampleJavaMod extends Mod {

    public ExampleJavaMod() {
    }

    @Override
    public void loadContent() {
        // 1. Tu nave inicial (Alpha) construye y mina a velocidad extrema
        UnitTypes.alpha.buildSpeed = 50f;
        UnitTypes.alpha.mineSpeed = 100f;
        UnitTypes.alpha.mineTier = 10;
        UnitTypes.alpha.health = 50000f;

        // 2. El taladro básico (casteado a Drill) mina cualquier mineral súper rápido
        Drill taladro = (Drill) Blocks.mechanicalDrill;
        taladro.tier = 10;
        taladro.drillTime = 5f;
        taladro.itemCapacity = 15000;

        // 3. La torreta Duo (casteada a Turret) dispara a todo el mapa sin parar
        Turret duo = (Turret) Blocks.duo;
        duo.reload = 2f;
        duo.range = 600f;
        duo.health = 15000;
    }
}
