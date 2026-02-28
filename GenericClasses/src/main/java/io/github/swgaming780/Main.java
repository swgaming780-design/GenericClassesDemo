package io.github.swgaming780;

import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee p1 = new Employee(
                "Luke",
                "Riley",
                "F56T79-1"
        );
        Employee p2 = new Employee(
                "Ariel",
                "More",
                "FW45654-2"
        );

        HashMap<String, Employee> Employees = new HashMap<>();
        Employees.put("F56T79-1", p1);
        Employees.put("FW45654-2", p2);

        Employees.get("F56T79-1");
    }
}