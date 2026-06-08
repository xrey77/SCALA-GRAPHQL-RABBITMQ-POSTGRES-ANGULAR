// src/main/scala/graphql/GraphQLApi.scala
package graphql

import caliban.schema.Schema.auto._ 
import caliban.graphQL
import caliban.RootResolver

object GraphQLApi {
  case class Queries(sayHello: String) 
  val resolver = RootResolver(Queries("Hello World"))

  val api = graphQL(resolver) 
  val interpreter = api.interpreter
}
