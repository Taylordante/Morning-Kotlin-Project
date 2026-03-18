import java.security.Principal

fun main() {

    //Starndard Library Functions - Already exist

    var number = Math.sqrt(169.0)
    println(number)


    var num = Math.max(23, 56)
    println(num)

    day()
    student("John",17)
    student("James",12)

}

//User-defined Functions
fun day(){
    println("Today is Wednesday")
}

fun student(name: String,age: Int){
    println("$name is $age years old")




}












