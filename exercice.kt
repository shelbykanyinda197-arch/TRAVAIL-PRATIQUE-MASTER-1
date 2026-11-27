fun main (){
    try {
        val numbers = listof(10, 20, 30)
        val number = numbers [10]
        println (number)
    }catch (e : NumberFormatException){
        println("Invalid number")
    } catch (e:IndexOutOfBoundsException){
        println ("The index does not exist")
    }
}