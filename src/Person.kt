class Person(val name: String) {
    var age: Int = 0
    constructor(name: String, age: Int): this(name) {
        this.age = age
    }
}

fun main() {
    val person = Person("Bob", 30)
    println("${person.name}, ${person.age}")
}