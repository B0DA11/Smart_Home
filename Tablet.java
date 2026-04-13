class Tablet extends Device{
    double screenDimensions;
    
    Tablet(String modelName,int Price,double screenDimensions){
        super(modelName,Price);
        this.screenDimensions=screenDimensions;
        System.out.println("Model : "+modelName +" , "+"Price : "+Price + " , "+"Screen Dimensions : "+screenDimensions);
    }
}