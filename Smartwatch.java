class Smartwatch extends Device{
    boolean healthSensors;
    
    Smartwatch(String modelName,int Price,boolean healthSensors){
        super(modelName,Price);
        this.healthSensors=healthSensors;
        System.out.println("Model : "+modelName +" , "+"Price : "+Price + " , "+"Health Sensors : "+healthSensors);
    }
}    