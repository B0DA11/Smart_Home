class Smartphone extends Device{
    String operatingSystem;
    
    Smartphone(String modelName,int Price,String operatingSystem){
        super(modelName,Price);
        this.operatingSystem=operatingSystem;
        System.out.println("Model : "+modelName +" , "+"Price : "+Price + " , "+"Operating System : "+operatingSystem);
    }
}