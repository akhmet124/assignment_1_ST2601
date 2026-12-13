public class Freelancer {
    private String name;
    private String skill;
    private double hourlyRate;


    public Freelancer(String name, String skill, double hourlyRate) {
        this.name = name;
        this.skill = skill;
        this.hourlyRate = hourlyRate;
    }

    // 3. Геттеры и сеттеры (можно сгенерировать через Alt + Insert -> Getter and Setter)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    // 4. Метод
    public void displayInfo() {
        System.out.println("Фрилансер: " + name + " | Навык: " + skill + " | Ставка: $" + hourlyRate + "/час");
    }
}
