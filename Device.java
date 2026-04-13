class Device{
    static int count=0;
    String modelName;
    int Price;
    
    Device(String modelName,int Price){
        this.Price=Price;
        this.modelName=modelName;
        count++;
    }
}