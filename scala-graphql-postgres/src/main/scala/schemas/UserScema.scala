// // src/main/scala/graphql/schemas/UserSchema.scala
// package schemas

// package schemas

// import caliban.GraphQL.graphQL
// import caliban.RootResolver
// import caliban.schema.GenericSchema
// import caliban.schema.Schema
// import models.User
// import scala.Option
// import repositories.UserRepository
// import zio.Task

// object CalibanSchema extends GenericSchema[Any] {
//   import auto._ 

//   case class IdArgs(id: Int)
//   case class Queries(user: IdArgs => Task[Option[User]])

//   implicit val queriesSchema: Schema[Any, Queries] = gen[Queries]
// }

