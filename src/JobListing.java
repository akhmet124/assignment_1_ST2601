public class JobListing  {
    private String title;
    private double budget;
    private boolean isOpen;


    public JobListing(String title, double budget) {
        this.title = title;
        this.budget = budget;
        this.isOpen = true;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    // 4. Обычный метод (вывод информации о заказе)
    public void displayInfo() {
        System.out.println("Заказ: " + title + " | Бюджет: $" + budget + " | Открыт: " + isOpen);
    }
}

