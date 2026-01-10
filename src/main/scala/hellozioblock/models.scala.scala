package hellozioblock

import zio.blocks.schema.*
import zio.blocks.schema.json.*

case class Address(street: String, city: String)
case class Person(name: String, age: Int, address: Address) derives Schema

object Person extends CompanionOptics[Person] {
//  given Schema[Person] = Schema.derived
  val name: Lens[Person, String] = $(_.name)
  val age: Lens[Person, Int] = $(_.age)
  val streetName: Lens[Person, String] = $(_.address.street)

  given codec: JsonBinaryCodec[Person] = Schema
    .derived[Person]
    .derive(
      JsonBinaryCodecDeriver.withDiscriminatorKind(DiscriminatorKind.None)
    )
}

sealed trait Animal derives Schema
case class Dog(name: String) extends Animal
case class Cat(name: String) extends Animal

object Animal extends CompanionOptics[Animal] {

  given codec: JsonBinaryCodec[Animal] = Schema
    .derived[Animal]
    .derive(
      JsonBinaryCodecDeriver.withDiscriminatorKind(DiscriminatorKind.None)
    )
}
