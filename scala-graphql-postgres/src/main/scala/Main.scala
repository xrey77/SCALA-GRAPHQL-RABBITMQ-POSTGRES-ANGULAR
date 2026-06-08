// src/main/scala/Main.scala
import caliban.PekkoHttpAdapter
import sttp.tapir.server.pekkohttp.PekkoHttpServerOptions
import org.apache.pekko.http.scaladsl.server.Route
import org.apache.pekko.actor.ActorSystem
import org.apache.pekko.http.scaladsl.Http
import org.apache.pekko.http.scaladsl.server.Directives._
import zio.{Runtime, Unsafe}
import scala.concurrent.ExecutionContextExecutor
import graphql.GraphQLApi

object MainApp extends App {
  implicit val system: ActorSystem = ActorSystem("graphql-pekko-system")
  implicit val executionContext: ExecutionContextExecutor = system.dispatcher
  
  implicit val runtime: Runtime[Any] = Runtime.default
  val interpreter = Unsafe.unsafe { implicit u =>
    runtime.unsafe.run(GraphQLApi.interpreter).getOrThrow()
  }

  val route: Route = {
    val httpInterpreter = caliban.interop.tapir.HttpInterpreter(interpreter)
    val adapter = caliban.PekkoHttpAdapter(PekkoHttpServerOptions.default(executionContext))

    path("graphql") {
      adapter.makeHttpService(httpInterpreter)
    } ~
    path("playground") {
        adapter.makeGraphiqlService(apiPath = "/graphql") 
    }
  }

  val bindingFuture = Http().newServerAt("localhost", 8080).bind(route)
  println("Server online at http://localhost:8080/playground")

  scala.io.StdIn.readLine()
  bindingFuture
    .flatMap(_.unbind())
    .onComplete(_ => system.terminate())
}
