import org.apache.commons.collections.list.LazyList
import org.apache.spark.SparkContext
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions.{col, column, lit, when}
import org.apache.spark.sql.types.{IntegerType, StringType, StructField, StructType}
 object Assignment1 {
   def main(args: Array[String]): Unit = {

     val spark = SparkSession.builder()
       .appName("assignment_1")
       .master("local[*]")
       .getOrCreate()

     import spark.implicits._

     //      val employees = List(
     //          (1, "AJAY", 28),
     //          (2, "VIJAY", 35),
     //          (3, "MANOJ", 22)).toDF("id", "name", "age")
     //
     //      val df= employees.select(col("id"),col("name"),col("age"),
     //      when(col("age")>=18,true).otherwise(false).alias("is_adult")).show()
     //      val grades = List(
     //        (1, 85),
     //        (2, 42),
     //        (3, 73)
     //      ).toDF("student_id", "score")
     //
     //      val df= grades.select(col("student_id"),col("score"),
     //        when(col("score")>=50,"Pass").otherwise("Fail").alias("grades")).show()
//     try {
//       val products = List(
//         (1, 30.5),
//         (2, 150.75),
//         (3, 75.25)
//       ).toDF("product_id", "price")
//
//       def assig(df: DataFrame): DataFrame = {
//         df.select(col("product_id"), col("price"),
//           when(col("price") < 50, "Cheap").when(col("price") >= 50 && col("price") <= 100, "Moderate")
//             .otherwise("Expensive").alias("category"))
//       }
//       assig(products).show()
//     }
//     catch{
//       case ex : Exception=>{
//                   print("an error occured")
//       }
//     }
//     finally{
//            print("i am finally block")
//     }
     try {
       val events = List((1, "2024-07-27"),
         (2, "2024-12-25"),
         (3, "2025-01-01")
       ).toDF("event_id", "date")

       def assig(df: DataFrame): DataFrame = {
         df.select(col("event_id"), col("date"),
           when(col("date").isin("2024-12-25","2025-01-01"),true)
             .otherwise(false).alias("Is_holiday"))
       }
       assig(events).show()
     }
     catch{
       case ex : Exception=>{
         print("an error occured")
       }
     }
     finally{
       print("i am finally block")
     }
   }
 }