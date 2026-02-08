class Node[T](var data: T, var next: Option[Node[T]] = None)

  class LinkedList[T] {


    var head: Option[Node[T]] = None

    def append(data: T): Unit = {
      val newNode = new Node(data)

      if (head.isEmpty) {
        head = Some(newNode)
      }
      else {

        var current = head
        while (current.get.next.isDefined) {
          current = current.get.next
        }
        current.get.next = Some(newNode)

      }
    }

    def display(): Unit = {
      var current = head
      while (current.isDefined) {
        print(current.get.data + " -> ")
        current = current.get.next
      }
      //    println("null")
    }

    def display1(): Unit = {
      var current = head
      while (current.isDefined) {
        println(current.get.next + " -> ")
        current = current.get.next
      }
      //    println("null")
    }

    def addatstart(data: T): Unit = {
      val fresh = new Node(data)

      fresh.next = head
      head = Some(fresh)

    }

    def delatstart(): Unit = {

      if (head.isDefined) {
        val adress = head.get.next
        head.get.next = null
        head = adress
      }

    }
//      def delete(data: T): Unit = {
//        head = deleteNode(head, data)
//      }
    //
//      private def deleteNode(node: Option[Node[T]], data: T): Option[Node[T]] = {
//        var current = node
//        var prev: Option[Node[T]] = None
//
//        while (current.isDefined && current.get.data != data) {
//          prev = current
//          current = current.get.next
//        }
//
//        if (prev.isEmpty) {
//          if (current.isDefined) {
//            current = current.get.next
//          }
//        } else {
//          if (current.isDefined) {
//            prev.get.next = current.get.next
//          } else {
//            prev.get.next = None
//          }
//        }
//
//        node
//      }


  }

  object second {
    def main(args: Array[String]): Unit = {
      val obj = new LinkedList[Int]
//      val obj = new LinkedList[String]
//
//      obj.append("Kavin")
//      obj.append("Karthik")
//      obj.append("Vijay")
//      obj.append("Veer")
//      obj.append("King")
      obj.append(10)
      obj.append(20)
      obj.append(30)
      obj.append(40)
      obj.append(50)

      println("Linked List:")
      obj.display()

      println()

      println("adresses of Linked List:")
      obj.display1()

      obj.addatstart(25)

      println("Linked List:")
      obj.display()

      println()

      println("adresses of Linked List:")
      obj.display1()

      obj.delatstart()

      println("Linked List:")
      obj.display()

      println()

      println("adresses of Linked List:")
      obj.display1()
//          obj.delete(40)
//          println("\nLinked List after deleting 2:")
//          obj.display()


    }
  }