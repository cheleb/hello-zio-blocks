import hellozioblock.*

import zio.blocks.schema.*
import zio.blocks.schema.json.*

extension [A](a: A)(using codec: JsonBinaryCodec[A])
  def asJson =
    codec
      .encodeToString(a)

@main def hello(): Unit =
  val person = Person("John Doe", 30, Address("123 Main St", "Anytown"))
  // Use for access/modification
  val updated = Person.age.replace(person, 42)

  println(s"Original age: ${person.age}, Updated age: ${updated.age}")
  println(String(Person.codec.encode(person)))
  println(person.asJson)

  val medor = Dog("Medor")
  val felix = Cat("Felix")

  val animals = List(medor, felix)

  given codecGen[A: Schema: JsonBinaryCodec]: JsonBinaryCodec[List[A]] =
    Schema
      .derived[List[A]]
      .derive(
        JsonBinaryCodecDeriver.withDiscriminatorKind(
          DiscriminatorKind.Field("@type")
        )
      )

  println(animals.asJson)
