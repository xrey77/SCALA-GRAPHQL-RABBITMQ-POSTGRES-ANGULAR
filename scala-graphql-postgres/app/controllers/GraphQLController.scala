package controllers

import javax.inject._
import play.api.mvc._
import caliban.PlayAdapter
import caliban.interop.play.implicits._
import zio.Runtime

@Singleton
class GraphQLController @Inject()(cc: ControllerComponents) extends AbstractController(cc) {

  // Replace with your actual Caliban interpreter instance
  val interpreter = MyGraphQLApi.api.interpreter 

  implicit val runtime: Runtime[Any] = Runtime.default

  // 1. The execution endpoint (Handles the application GraphQL payloads)
  def graphql: Action[AnyContent] = Action.async { implicit request =>
    PlayAdapter.makeHttpService(interpreter).apply(request)
  }

  // 2. The UI Playground endpoint (Must serve raw HTML text)
  def playground: Action[AnyContent] = Action {
    // Points the UI interface back to the POST /graphql endpoint
    val htmlContent = caliban.GraphQLPlayground.html(graphQLFolder = "/graphql")
    
    // Explicitly return HTML content type instead of JSON chunks
    Ok(htmlContent).as("text/html")
  }
}
