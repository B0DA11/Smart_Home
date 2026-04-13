class SmartTV extends Device{
    int Resolution;
    
    SmartTV(String modelName,int Price,int Resolution){
        super(modelName,Price);
        this.Resolution=Resolution;
        System.out.println("Model : "+modelName +" , "+"Price : "+Price + " , "+"Resolution : "+Resolution);
    }
}