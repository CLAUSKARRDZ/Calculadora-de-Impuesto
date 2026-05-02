import java.util.Scanner;

public class RefrescosImpuesto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Presentaciones y volúmenes en litros (ml convertidos: 350ml=0.35L, 500ml=0.5L)
        String[] presentaciones = {
            "350 ml (0.35 L)", "500 ml (0.5 L)", "1.25 L", "1.5 L", 
            "1.75 L", "2 L", "2.5 L", "3 L"
        };
        double[] volumenLitros = {0.35, 0.5, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0};
        double tasaImpuesto = 3.0818; // Pesos por litro
        
        System.out.println("=== Programa para Calcular Impuestos en Refrescos (a partir de 2026) ===");
        System.out.println("Tasa de impuesto: 3.0818 pesos por litro.");
        System.out.println("Ingrese el precio base para cada presentación (solo números >0).\n");
        
        for (int i = 0; i < presentaciones.length; i++) {
            System.out.println("Presentación " + (i + 1) + ": " + presentaciones[i]);
            System.out.print("Precio base (pesos): ");
            
            if (sc.hasNextDouble()) {
                double precioBase = sc.nextDouble();
                if (precioBase > 0) {
                    double impuesto = volumenLitros[i] * tasaImpuesto; // Operador aritmético: multiplicación
                    double precioFinal = precioBase + impuesto; // Operador aritmético: suma
                    
                    System.out.printf("  Impuesto calculado: %.4f pesos\n", impuesto);
                    System.out.printf("  Precio final: %.4f pesos\n", precioFinal);
                    System.out.println("----------------------------------------");
                } else {
                    System.out.println("  Error: Precio debe ser mayor a 0. Usando 0 como default.");
                    double impuesto = volumenLitros[i] * tasaImpuesto;
                    double precioFinal = 0 + impuesto;
                    System.out.printf("  Impuesto calculado: %.4f pesos\n", impuesto);
                    System.out.printf("  Precio final: %.4f pesos\n", precioFinal);
                    System.out.println("----------------------------------------");
                }
            } else {
                System.out.println("  Error: Entrada inválida (debe ser un número). Usando 0 como default.");
                sc.next(); // Limpiar buffer para entrada no numérica
                double impuesto = volumenLitros[i] * tasaImpuesto;
                double precioFinal = 0 + impuesto;
                System.out.printf("  Impuesto calculado: %.4f pesos\n", impuesto);
                System.out.printf("  Precio final: %.4f pesos\n", precioFinal);
                System.out.println("----------------------------------------");
            }
        }
        
        System.out.println("\n=== Cálculo completado. Fin del programa. ===");
        sc.close();
    }
}