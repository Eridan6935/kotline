import kotlin.random.Random

fun main(){
    val gre = mutableListOf<Int>()
    var stop = true
    while(stop){
        val rand = Random.nextInt(10, 1000)
        for(i in gre){
            if(rand != gre[i]){
                gre.add(rand)
                println(rand)
            }else if(i >= 1000){
                println("Index: $i")
                stop = false
            }else{
                continue
            }
        }
    }
}