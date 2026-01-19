//import org.apache.commons.collections.list.LazyList
//import org.apache.spark.SparkContext
//
//object Jan2 {
//def main(args:Array[String]):Unit= {
////    val sc = new SparkContext("local[4]","spark-owner")
////    val rdd1 = sc.textFile("C:/Users/Dhinesh/Desktop/kavin.txt")
////    val rdd2 = rdd1.flatMap(x=>x.split(" "))
////    val rdd3 = rdd2.map(x=> (x,1))
////    val rdd4 =  rdd3.reduceByKey((x,y)=>(x+y))
////    val rdd5 = rdd4.sortBy(x => x._2, false)
////    rdd5.collect().foreach(println)
////    scala.io.StdIn.readInt()
////
//val str = LazyList.range(1,1000000)
//  val a = str.take(10)
//  print(a)
//}}
