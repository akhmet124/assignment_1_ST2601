public class Portal {
    private String portalName;
    private int totalJobs;

    public Portal(String portalName) {
        this.portalName = portalName;
        this.totalJobs = 0;
    }


    public String getPortalName() {
        return portalName;
    }

    public void setPortalName(String portalName) {
        this.portalName = portalName;
    }

    public int getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(int totalJobs) {
        this.totalJobs = totalJobs;
    }


    public void postJob(JobListing job) {
        totalJobs++;
        System.out.println("На бирже " + portalName + " опубликован заказ: " + job.getTitle());
    }

    public void assignJob(JobListing job, Freelancer freelancer) {
        if (job.isOpen()) {
            job.setOpen(false);
            System.out.println("Заказ \"" + job.getTitle() + "\" назначен исполнителю " + freelancer.getName());
        } else {
            System.out.println("Заказ \"" + job.getTitle() + "\" уже закрыт.");
        }
    }
}
