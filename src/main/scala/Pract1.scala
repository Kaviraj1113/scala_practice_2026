import org.apache.spark.SparkContext

object Pract1 {
  def main(args:Array[String]):Unit= {
    val data1 = List(1,2,3,4,6,6,12)
    val data2 = List(5,6,7,8,9,13,4)
    val sc = new SparkContext("local[*]","Kavin-spark")
    val rdd1 = sc.parallelize(data1)
    val rdd2 = sc.parallelize(data2)
    val dup = rdd1.distinct()
    //val rdd3 = dup.union(rdd2)
    //val rdd3 = dup.intersection(rdd2)
    val rdd3 = dup.cartesian(rdd2)
    rdd3.collect().foreach(println)
    //rdd3.coalesce(1).saveAsTextFile("C://Users/Dhinesh/Documents/pract1_output1")
    scala.io.StdIn.readInt()
  }

}
