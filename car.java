class Car{
    String make;
    String model;
    int year;
    Car(String make,String model,int year){
        this.make=make;
        this.model=model;
        this.year=year;
    }
    void displayinfo(){
        System.out.println("make"+make+"model"+model+"year"+year);
    }
    public static void main(String[]args){
        Car[] cars =new Car[3];
        cars[0] = new Car("Toyota","camry","2020");
        cars[1] = new Car("honda","camry","2021");
        cars[3] = new Car("ford","camry","2000");
        for(Car c: cars){
            c.displayinfo();
        }
        cars[1]=null;
        cars[2]=null;
        System.gc();
        System.out.println("requested garbage collection");
        System.out.println("end of main method");

    }
}
