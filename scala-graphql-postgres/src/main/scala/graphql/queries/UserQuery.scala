// // src/main/scala/graphql/queries/UserQuery.scala
// package graphql.queries

// import caliban.graphQL
// import caliban.RootResolver
// import caliban.InputValue.StringValue
// import zio._
// import repositories.UserRepository
// import models.User

// // case class User(firstname: String, lastname: String, email: String)
// case class UserIdArg(id: String)

// case class Queries(getUser: UserIdArg => UIO[Option[User]])

// object UserQuery {

//   val queries = Queries(arg => ZIO.succeed(Some(User(firstname, lastname, email, mobile, username))))

//   // Turning your simple resolver into a GraphQL API definition
//   val api = graphQL(RootResolver(queries))

//   // 4. Fixed InputValue mapping
//   val variables = Map("userId" -> StringValue("123"))

//   // 5. Fixed ZIO 2 Layer initialization
//   val live: URLayer[Any, UserRepository] = ZLayer.succeed(new UserRepository())
// }
