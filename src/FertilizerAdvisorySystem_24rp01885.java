class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;

    // Constructor
    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel,
                        double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    // Getters
    public String getFarmerId()
    {
        return farmerId;
    }
    public String getDistrictName()
    {
        return districtName;
    }
    public double getNitrogenLevel()
    { return nitrogenLevel;
    }
    public double getPhosphorusLevel()
    { return phosphorusLevel;
    }
    public double getPotassiumLevel()
    { return potassiumLevel;
    }
    public String getCropType()
    {
        return cropType;
    }

    // Check if balanced
    public boolean isBalanced() {
        return (nitrogenLevel >= 20 && nitrogenLevel <= 100) &&
                (phosphorusLevel >= 20 && phosphorusLevel <= 100) &&
                (potassiumLevel >= 20 && potassiumLevel <= 100);
    }

    // Calculate fertilizer recommendation
    public String calculateFertilizerNeeded() {
        // Handle invalid readings
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading");
        }

        // Identify deficiencies or excess
        String deficient = "";
        String excess = "";

        if (nitrogenLevel < 20) deficient += "Nitrogen ";
        if (phosphorusLevel < 20) deficient += "Phosphorus ";
        if (potassiumLevel < 20) deficient += "Potassium ";

        if (nitrogenLevel > 100) excess += "Nitrogen ";
        if (phosphorusLevel > 100) excess += "Phosphorus ";
        if (potassiumLevel > 100) excess += "Potassium ";

        if (!deficient.isEmpty()) {
            return "DEFICIENT - High application needed for " + deficient.trim();
        } else if (!excess.isEmpty()) {
            return "EXCESS - Reduce " + excess.trim() + " application";
        } else {
            return "OPTIMAL - Maintenance fertilizer only";
        }
    }
}
public class FertilizerAdvisorySystem_24rp01885 {

    public static void processSamples(SoilAnalysis[] samples) {
        int balancedCount = 0;
        int deficientCount = 0;
        int invalidCount = 0;

        for (SoilAnalysis sample : samples) {
            try {
                String result = sample.calculateFertilizerNeeded();
                System.out.println("Farmer ID: " + sample.getFarmerId() +
                        ", District: " + sample.getDistrictName() +
                        ", Crop Type: " + sample.getCropType());
                System.out.println("Result: " + result);
                System.out.println("-------------------------------------");

                if (sample.isBalanced()) {
                    balancedCount++;
                } else if (result.contains("DEFICIENT")) {
                    deficientCount++;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Farmer ID: " + sample.getFarmerId() +
                        " - Error: " + e.getMessage());
                System.out.println("-------------------------------------");
                invalidCount++;
            }
        }

        System.out.println("===== Summary Report =====");
        System.out.println("Balanced samples: " + balancedCount);
        System.out.println("Deficient samples: " + deficientCount);
        System.out.println("Invalid samples: " + invalidCount);
    }

    public static void main(String[] args) {
        SoilAnalysis[] samples = {
                new SoilAnalysis("F001", "Kirehe", 50, 70, 80, "Maize"),     // balanced
                new SoilAnalysis("F002", "Bugesera", 10, 45, 60, "Rice"),     // deficient
                new SoilAnalysis("F003", "Nyagatare", 110, 90, 85, "Beans"),    // excess
                new SoilAnalysis("F004", "Gatsibo", -5, 40, 60, "Maize"),  // invalid
                new SoilAnalysis("F005", "Huye", 15, 15, 18, "Rice")  // one deficient
        };

        processSamples(samples);
    }
}
