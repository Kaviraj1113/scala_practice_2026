import org.apache.commons.collections.list.LazyList
import org.apache.spark.SparkContext
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions.{col, column, initcap, lit, when}
import org.apache.spark.sql.types.{IntegerType, StringType, StructField, StructType}
//
//import java.io.FileNotFoundException
object Jan2 {
def main(args:Array[String]):Unit= {
//    val sc = new SparkContext("local[4]","spark-owner")
//    val rdd1 = sc.textFile("C:/Users/Dhinesh/Desktop/kavin.txt")
//    val rdd2 = rdd1.flatMap(x=>x.split(" "))
//    val rdd3 = rdd2.map(x=> (x,1))
//    val rdd4 =  rdd3.reduceByKey((x,y)=>(x+y))
//    val rdd5 = rdd4.sortBy(x => x._2, false)
//    rdd5.collect().foreach(println)
//    scala.io.StdIn.readInt()
////
//val str = LazyList.range(1,1000000)
//  val a = str.take(10)
//  print(a)

//    val spark = SparkSession.builder()
//               .appName("Spark-prog")
//               .master("local[*]")
//               .getOrCreate()

  //val ddlschema="ID Int,Name String,Age Int"
//
//    val pgschema=StructType(List(
//        StructField("ID",IntegerType,nullable=true),
//        StructField("Name",StringType,nullable=true),
//        StructField("Age",IntegerType,nullable=true)
//    ))
//
//    val df = spark.read.format("csv")
//            .option("header",true)
//            .schema(ddlschema)
//            .option("mode","PERMISSIVE")
//            .option("path","C://Users/Dhinesh/Documents/Book.csv")
//            .load()
//
//    df.select(col("ID"),column("Age")).show()
//    df.select(
//        col("ID"),
//        col("Name"),
//        col("Age"),
//        when(col("Age")<30,"eligible")
//          .when(col("age")>31 && col("age")<41,"getting eligible")
//          .otherwise("not eligible").alias("status")
//    ).show()
    //df.printSchema()
//
//    val mylist=List(
//        (1,"mohan",56),
//        (2,"veer",45),
//        (3,"vinay",67)
//    )
//
//    val df=spark.createDataFrame(mylist)
//
//    val df2=df.toDF("id","name","age")
//
//    df2.select(col("id"),col("name"),col("age"),
//        when(col("age")>55,"eleigible").otherwise("not-eligible").alias("status")).show()
//val employees = List(
//    (1, "AJAY", 28),
//    (2, "VIJAY", 35),
//    (3, "MANOJ", 22)
//)
//    val df=spark.createDataFrame(employees)
//    val df2 = df.toDF("id", "name", "age")
//    df2.select(col("id"),col("name"),col("age"),
//    when(col("age")>=18,true).otherwise(false).alias("is_adult")).show()
//
//    df2.createOrReplaceTempView("kavin")
//
//    spark.sql(
//     """
//       select * , case when age>55 then "eligible"  else "not-eligible"
//       end as status from kavin
//    """
//    ).show()
    //try {
//        print(" am entering try block ")
//        val mylist = List(
//            (1, "mohan", 56),
//            (2, "veer", 45),
//            (3, "vinay", 67)
//        )
//        val df = spark.createDataFrame(mylist)
//        val df2 = df.toDF("id", "name", "Aage")
//        def isEligible(df: DataFrame): DataFrame = {
//            df.select(col("id"),
//                when(col("age") > 55, lit("eleigible")).otherwise(lit("not-eligible")).alias("status")
//            )
//        }
//    isEligible(df2).show()
//    }
//    catch{
//        case ex : Exception=>{
//            print("an error occured")
//        }
//    }
//    finally{
//        print("i am finally block")
//    }
//import spark.implicits._
//val df = List("kaviraj ulagarajan").toDF("Name")
//  val df2 = df.withColumn("cam_name",initcap(col("Name")))
//df2.show()
}}
