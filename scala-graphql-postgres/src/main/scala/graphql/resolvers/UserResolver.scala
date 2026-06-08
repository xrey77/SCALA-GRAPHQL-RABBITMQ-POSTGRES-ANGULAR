// // src/main/scala/graphql/resolvers/UserResolver.scala
// package resolvers

// import scala.concurrent.Future
// import zio.ZIO
// import scala.concurrent.ExecutionContext
// import models.User
// // Ensure you import Caliban's RootResolver and your UserRepository
// import caliban.RootResolver 
// import repositories.UserRepository 

// case class UsersArgs(offset: Int, limit: Int)
// case class IdArgs(id: Int)

// case class Queries(
//   users: UsersArgs => ZIO[Any, Throwable, Seq[User]],
//   user: IdArgs => ZIO[Any, Throwable, Option[User]]
// )

// case class Mutations(
//   deleteUser: IdArgs => ZIO[Any, Throwable, Boolean]
// )

// // Wrap your factory method inside a companion or utility object
// object UserResolver {
//   def makeResolvers(repo: UserRepository)(implicit ec: ExecutionContext): RootResolver[Queries, Mutations, Unit] = {
//     RootResolver(
//       Queries(
//         users = args => ZIO.fromFuture(_ => repo.findAll(args.offset, args.limit)),
//         user  = args => ZIO.fromFuture(_ => repo.findById(args.id))
//       ),
//       Mutations(
//         deleteUser = args => ZIO.fromFuture(_ => repo.delete(args.id))
//       )
//     )
//   }
// }
