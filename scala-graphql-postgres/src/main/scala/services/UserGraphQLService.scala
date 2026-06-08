// // src/main/scala/services/UserGraphQLService.scala
// package services

// import javax.inject.{Inject, Singleton}
// import scala.concurrent.ExecutionContext
// import zio.ZIO
// import repositories.UserRepository
// import graphql._

// @Singleton
// class UserGraphQLService @Inject()(
//   repo: UserRepository
// )(implicit ec: ExecutionContext) {

//   val queries: Queries = ???
//   // Resolve Queries
//   private val queries = Queries(
//     users = args => ZIO.fromFuture(_ => repo.findAll(args.offset, args.limit)),
//     user = args => ZIO.fromFuture(_ => repo.findById(args.id))
//   )

//   // Resolve Mutations
//   private val mutations = Mutations(
//     updateProfile = args => ZIO.fromFuture(_ => repo.updateProfile(args.id, args.profile)),
//     deleteUser = args => ZIO.fromFuture(_ => repo.delete(args.id)),
//     changePassword = args => ZIO.fromFuture(_ => repo.changePassword(args.id, args.password)),
//     updateUserpic = args => ZIO.fromFuture(_ => repo.updateUserpic(args.id, args.userpic))
//   )

//   // Combine into a single Caliban API interpreter
//   val api = caliban.graphQL(caliban.RootResolver(queries, mutations))
// }
