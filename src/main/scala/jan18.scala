class A {
  def marry={
    println("I want to marry siva")
  }
}
class B extends A{
  override def marry={
    println("I want to marry Ramya")
  }
}
//class C extends B{
//  println("Iam class C")
//}

  object K{
    def main(args:Array[String]):Unit={


      val obj=new B()
      obj.marry
    }
}
