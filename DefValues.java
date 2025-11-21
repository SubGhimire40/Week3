public class DefValues {

    
    byte defaultByte;       
    short defaultShort;     
    int defaultInt;         
    long defaultLong;       
    
    float defaultFloat;     
    double defaultDouble;   

    char defaultChar;      
    boolean defaultBoolean; 
    
    
    /*  This demonstration only works for member variables (fields) of a class. 
      Local variables must be explicitly initialized before they are used. If a local variable is 
      used before initialization, the Java compiler will report a "variable might not have been initialized" error.
     */
    public static void main(String[] args) {
        DefValues def = new DefValues();

        System.out.println("--- Default Values for Primitive Member Variables ---");
        
        
        System.out.println("byte:    " + def.defaultByte);
        System.out.println("short:   " + def.defaultShort);
        System.out.println("int:     " + def.defaultInt);
        System.out.println("long:    " + def.defaultLong);
        
        System.out.println("float:   " + def.defaultFloat);
        System.out.println("double:  " + def.defaultDouble);

        System.out.println("char:    '" + def.defaultChar + (int)def.defaultChar + ")");
        System.out.println("boolean: " + def.defaultBoolean);
    }
}