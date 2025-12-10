public abstract class Asset {
    protected String description;
    protected int yearAcquired;
    protected double originalCost;

    public Asset(String description, int yearAcquired,
                 double originalCost) {
        this.description = description;
        this.yearAcquired = yearAcquired;
        this.originalCost = originalCost;
    }

    public String getDescription() {
        return description;
    }

    public int getYearAcquired() {
        return yearAcquired;
    }


    // this is complaining because i have a DEFINITION for an abstract method
    // that does NOT make sense - you can only get the value for  a specific asset
    // like a HOME CAR or BOAT
    //public double getValue();

    public abstract void someMethod();
}
