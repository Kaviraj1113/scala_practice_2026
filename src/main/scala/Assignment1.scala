import org.apache.commons.collections.list.LazyList
import org.apache.spark.SparkContext
import org.apache.spark.sql.expressions.Window
import org.apache.spark.sql.{DataFrame, SparkSession, functions}
import org.apache.spark.sql.functions.{abs, avg, ceil, col, column, concat, concat_ws, count, current_date, date_format, datediff, dense_rank, desc, floor, hour, initcap, length, lit, max, min, minute, month, months_between, rank, regexp_extract, regexp_replace, round, row_number, sequence, split, substring, sum, to_date, to_timestamp, upper, when, year}
import org.apache.spark.sql.types.{IntegerType, StringType, StructField, StructType}


 object Assignment1 {
   def main(args: Array[String]): Unit = {


     val spark = SparkSession.builder()
       .appName("Kavin_spark")
       .master("local[*]")
       .getOrCreate()

     val input = args(0)
     val output = args(1)

     val df = spark.read
       .format("csv")
       .option("header",true)
       .option("path",input)
       .load()

     df.write
       .format("csv")
       .option("header",true)
       .option("path",output)
       .save()

//     df.show()

     import spark.implicits._

     //     try {
     //       val documents = List(
     //         (1, "The quick brown fox"),
     //         (2, "Lorem ipsum dolor sit amet"),
     //         (3, "Spark is a unified analytics engine")
     //       ).toDF("doc_id", "content")
     //
     //       def assig(df: DataFrame):DataFrame= {
     //         df.select(col("doc_id"), col("content"),
     //           when(col("content").contains("fox"), "Animal Related").
     //             when(col("content").contains("Lorem"), "Placeholder Text")
     //             .when(col("content").contains("Spark"), "Tech Related").otherwise("others").alias("category")
     //         )
     //       }
     //       assig(documents).show()
     //     }
     //     catch{
     //       case ex: Exception =>
     //       print("Inside catch block")
     //       }
     //   finally{
     //     print("In finally block")}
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
     //     df.select(col("login_id"), col("login_time"), when(hour(to_timestamp(col("login_time"),"HH:mm")) < 12,true)
     //       .otherwise(false).alias("Is_morning"))

     //       def assig(df: DataFrame): DataFrame = {
     //         df.select(col("customer_id"), col("email"),
     //           when(col("email") like "%gmail%","Gmail").when(col("email") like "%yahoo%","Yahoo")
     //             .otherwise("Other").alias("email_provider"))
     //     df.select(col("task_id"), col("start_date"),col("end_date"),
     //       when(datediff(col("end_date"),col("start_date"))+1 < 7,"short").
     //         when(datediff(col("end_date"),col("start_date"))+1 >= 7 && datediff(col("end_date"),col("start_date"))+1 <= 14,"Medium").
     //         otherwise("Long").alias("task_duration"))
     //       }
     //       assig(customers).show()
     //     try {
     //       val documents = List(
     //         (1, "The quick brown fox"),
     //         (2, "Lorem ipsum dolor sit amet"),
     //         (3, "Spark is a unified analytics engine")
     //       ).toDF("doc_id", "content")
     //
     //def assig(df: DataFrame): DataFrame = {
     //           df.select(col("doc_id"), col("content"),
     //             when(col("content") like "%fox%","Animal Related").
     //               when(col("content") like "%Lorem%","Placeholder Text").when(col("content") like "%Spark%","Tech Related").
     //               otherwise("None of the given").alias("content_category"))
     //}
     //       assig(documents).show()
     //     }
     //     catch{
     //       case ex : Exception=>
     //         print("an error occured")
     //     }
     //     finally{
     //       print("i am finally block")
     //     }

     //     val data = List(
     //       (" Karthik ", "Data Engineer", "karthik@gmail.com", "123-456-7890"),
     //       ("Pratik", "spark developer", "pratik123@yahoo.com", "987-654-3210"),
     //       ("Vinay ", "BIG DATA lead", "vinay@outlook.com", "111-222-3333"),
     //       ("vijay", "aws engineer", "vijay99@gmail.com", "444-555-6666"),
     //       (" Veer", "Cloud Architect", "veer@company.org", "777-888-9999")
     //     ).toDF("name", "role", "email", "phone")
     //
     //     val df = data.select(concat(col("name"),lit("-"),col("role")).alias("naro"))
     //     df.show(false)
//     try {
//       val data = List(
//         ("karthik", "Migration", 240, "2018-01-10", 80),
//         ("pratik", "Testing", 200, "2020-07-15", 30),
//         ("veer", "Analytics", 180, "2022-10-01", 10),
//         ("veena", "Recruitment", 220, "2019-03-05", 60)
//       )
//
//       val df = data.toDF("name", "project", "monthly_hours", "join_date", "overtime_hours")
//
//       def assig(df: DataFrame): DataFrame = {
//         val df1 = df.withColumn("Proj_code", concat(substring(col("project"),1,3), lit("_"), substring(col("name"),1,1)))
//
//         val df2 = df1.withColumn("Avg_WH", col("monthly_hours") / 4)
//
//         val df3 = df2.withColumn("ot_ratio", round(col("overtime_hours")/col("monthly_hours"),2))
//
//         val df4 = df3.withColumn("Bo_status",when(col("Avg_WH") > 50 && col("ot_ratio") > 0.25,"CRITICAL")
//           .when(col("Avg_WH") >= 40 && col("Avg_WH") <= 50,"WARNING").otherwise("Normal"))
//
//         df4
//       }
//
//       assig(df).show()
//     }
//     catch{
//       case ex : Exception=>{
//         print("an error occured")
//       }
//     }
//     finally{
//       print("i am finally block")
//     }
// }}
//try {
//  val data = List(
//    ("karthik", "Cloud", 200000, "2021-01-15", 160000),
//    ("pratik", "Automation", 120000, "2022-06-10", 110000),
//    ("veer", "Analytics", 80000, "2023-03-01", 75000),
//    ("veena", "Leadership", 150000, "2020-09-20", 140000)
//  )
//
//  val df = data.toDF("name", "skill_track", "training_cost", "training_date", "post_training_salary")

//  df.createOrReplaceTempView("SQL_Prog")
//
//  def assign(df: DataFrame): DataFrame = {
//   val df2 = spark.sql(
//   """
//   SELECT *,
//     abs(round((post_training_salary - training_cost) / Mon_training)) as ROI_score,
//     CASE WHEN abs(round((post_training_salary - training_cost) / Mon_training)) > 5000 AND Mon_training > 12 THEN 'HIGH_ROI'
//       WHEN abs(round((post_training_salary - training_cost) / Mon_training)) BETWEEN 2000 AND 5000 THEN 'GOOD'
//       WHEN abs(round((post_training_salary - training_cost) / Mon_training)) < 2000 THEN 'LOW_ROI'
//       ELSE 'REVIEW'
//     END AS ROI_Category
//   FROM (
//     SELECT *,
//	   concat(upper(name), '#', length(skill_track)) AS Skill_ID,
//     floor(months_between(current_date(), to_date(training_date))) AS Mon_training
//	   FROM SQL_Prog) A
//   """
// )
// df2
//}
//
//     val df = List("A quick brown fox jumps over the lazy dog").toDF("col1")
//     df.select(regexp_extract(col("col1"),"([A-Za-z]+)", 1).alias("1"),
//       regexp_extract(col("col1"),"\\s([A-Za-z]+)", 1).alias("2"),
//       regexp_extract(col("col1"),"\\s\\s+([A-Za-z]+)", 1).alias("3"),
//           regexp_extract(col("col1")," (\\s+\\s [A-Za-z]+)", 1).alias("4"),
//           regexp_extract(col("col1")," ([A-Za-z]+)", 1).alias("4"),
//           regexp_extract(col("col1")," ([A-Za-z]+)", 1).alias("5"),
//           regexp_extract(col("col1")," ([A-Za-z]+)", 1).alias("6"),
//           regexp_extract(col("col1")," ([A-Za-z]+)", 1).alias("7"),
//           regexp_extract(col("col1")," ([A-Za-z]+)", 1).alias("8"),
//           regexp_extract(col("col1"),"([A-Za-z]+)$", 1).alias("9")
//     ).show()
//assign(df).show()
//}
//catch{
//  case ex : Exception=>{
//    print("an error occured")
//  } }
//finally{
//  print("i am finally block")
//  }
//val df = List("Excellent product, good","Poor quality, not good","Good product, worth it").toDF("col1")
////Use split to extract the main product name and the variant from product_name
//  df.select(
//     regexp_extract(col("col1"),"((?i)[(Excellent|Poor|Good),]+)", 1).alias("keywords")
//   regexp_extract(col("col1"),"([A-Za-z]+)$",1).alias("variant")
//  ).show()
//   regexp_replace(regexp_replace(col("col1"),"c|C","Celcius"),"f|F","Fahrenheit")).show()

//     val df = List(
//       ("City1", "2022-01-01", 10),
//       ("City1", "2022-01-02", 13),
//       ("City1", "2022-01-03", 11),
//       ("City2", "2022-01-01", 15),
//       ("City2", "2022-01-02", 14),
//       ("City2", "2022-01-03", 16)
//     ).toDF("City", "Date", "Temperature")
////
////    df.groupBy("City").agg(min(col("Temperature")),max(col("Temperature")),avg(col("Temperature"))).show()
//   df.createOrReplaceTempView("Kavin")
//     val df1 = spark.sql(
//       """
//         |select min(Temperature),max(Temperature),avg(Temperature),City
//         |from Kavin
//         |group by City
//         |""".stripMargin)
//     df1.show()

// val data = List(
//   ("Karthik", "Sales", 2023, 1200),
//   ("Ajay", "Marketing", 2022, 2000),
//   ("Vijay", "Sales", 2023, 1500),
//   ("Mohan", "Marketing", 2022, 1500),
//   ("Veer", "Sales", 2021, 2500),
//   ("Ajay", "Finance", 2023, 1800),
//   ("Kiran", "Sales", 2023, 1200),
//   ("Priya", "Finance", 2023, 2200),
//   ("Karthik", "Sales", 2022, 1300),
//   ("Ajay", "Marketing", 2023, 2100),
//   ("Vijay", "Finance", 2022, 2100),
//   ("Kiran", "Marketing", 2023, 2400),
//   ("Mohan", "Sales", 2022, 1000)
// ).toDF("name","dept","year","salary")
//
//     //  val window = Window.partitionBy(col("dept")).orderBy(desc("salary"))
//     //
//     //  df.filter(col("dept") === "Finance").select(col("name"), col("dept"),col("year"),col("salary")
//     //    ,dense_rank().over(window).alias("den_rank_emp"))
//
//def windowfunc(df: DataFrame):DataFrame= {
//  val df1 = df.createOrReplaceTempView("Kavin")
//  //25. Rank all employees based on their salaries in descending order across departments.
//  // Handle ties in a way that avoids gaps between ranks.
//  val df2 = spark.sql(
//    """
//       select *,
//       dense_rank() over(order by salary desc) as emp_rank
//       from Kavin
//    """
//  )
//  df2
//
//}
//     windowfunc(data).show()


//     val df1 = df.write

   }}