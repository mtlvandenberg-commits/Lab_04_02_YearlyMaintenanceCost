//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int maintenanceCostSpring = 100;
    int maintenanceCostSummer = 120;
    int maintenanceCostFall = 170;
    int maintenanceCostWinter = 110;
    int yearlyCost = 1;
    yearlyCost = maintenanceCostSpring + maintenanceCostFall + maintenanceCostWinter + maintenanceCostSummer;
    System.out.println("Maintenance costs:" + " Spring: " + maintenanceCostSpring + " Summer: " + maintenanceCostSummer
            + "Fall: " + maintenanceCostFall + " Winter: " + maintenanceCostWinter +" Total yearly costs = " + yearlyCost);
    }

