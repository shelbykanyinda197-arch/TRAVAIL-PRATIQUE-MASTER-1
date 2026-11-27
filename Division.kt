fun division (x : Int, y : Int) : Int {
    return x/y 
}
fun main (){
    try {
         println (division(2, 2))
    }
    catch(e : NumberFormatException) {
        println ("Invalid number")
        
    }
   
}