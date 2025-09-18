import java.util.ArrayList;
import java.util.List;

public class Battlefield {

    private static void loadInitialPrototypes(UnitRegistry registry) {
        InfantryUnit eliteSoldier = new InfantryUnit(
                "soldado de elite",
                25,
                15,
                new ArrayList<>(List.of("tiro preciso", "granada"))
        );
        registry.registerUnit("EliteSoldier", eliteSoldier);

        TankUnit heavyTank = new TankUnit(
                "tanque pesado",
                80,
                100,
                new ArrayList<>(List.of("canhão de cerco", "blindagem reforçada"))
        );
        registry.registerUnit("HeavyTank", heavyTank);

        AirUnit supersonicFighter = new AirUnit(
                "caça supersônico",
                120,
                40,
                new ArrayList<>(List.of("mísseis Ar-Ar", "evasão rápida"))
        );
        registry.registerUnit("SupersonicFighter", supersonicFighter);
    }

    public static void main(String[] args) {
        UnitRegistry registry = new UnitRegistry();
        loadInitialPrototypes(registry);
        System.out.println("--- protótipos iniciais carregados :D ---");

        System.out.println("\n--- criando exército com clones ---");
        Unit tank1 = registry.getClone("HeavyTank");
        Unit tank2 = registry.getClone("HeavyTank");
        Unit soldier1 = registry.getClone("EliteSoldier");

        System.out.println("tanque 1: " + tank1);
        System.out.println("tanque 2: " + tank2);
        System.out.println("soldado 1: " + soldier1);

        System.out.println("\n--- modificando o tanque 1 (adicionando habilidade 'Lança-chamas') ---");
        tank1.getAbilities().add("lança-chamas");

        System.out.println("tanque 1 (modificado): " + tank1);
        System.out.println("tanque 2 (inalterado): " + tank2);

        Unit tank3 = registry.getClone("HeavyTank");
        System.out.println("novo clone! (Tanque 3):  " + tank3);
        System.out.println("--> a habilidade 'lança-chamas' não aparece no tanque 2 nem no novo clone, provando o deep copy.");

        System.out.println("\n--------------------------------------------");
        System.out.println("# DESAFIO EXTENSÃO: PROTÓTIPO DINÂMICO ;D");
        System.out.println("---------------------------------------------\n");

        System.out.println("--- jogador cria e registra um novo protótipo: 'tanque laser' ---");
        Unit laserTankPrototype = new TankUnit(
                "tanque laser",
                150,
                70,
                new ArrayList<>(List.of("canhão de plasma", "escudo de energia"))
        );
        registry.registerUnit("LaserTank", laserTankPrototype);
        System.out.println("novo protótipo registrado com sucesso!");

        System.out.println("\n--- clonando o novo protótipo 'tanque laser' ---");
        Unit myLaserTank1 = registry.getClone("LaserTank");
        Unit myLaserTank2 = registry.getClone("LaserTank");

        System.out.println("tanque Laser 1: " + myLaserTank1);
        System.out.println("tanque Laser 2: " + myLaserTank2);
    }
}