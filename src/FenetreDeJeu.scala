import java.awt.Color
import java.awt.event.{MouseAdapter, MouseEvent}

class FenetreDeJeu(x: Int, y : Int) {

  // Let's make a window
  val gameWindow = new FunGraphics(x, y, "Extrême Démineur")

  var totalWindow : Array[Array[Color]] = Array.ofDim[Color](x,y)

  for(a <- 0 to x){
    for(b <- 0 to y){

    }
  }

  var redSquare : Array[Array[Color]] = Array.ofDim[Color](x,y)
  var blueSquare : Array[Array[Color]] = Array.ofDim[Color](x,y)

  def fastDrawSquare(cx: Int, cy: Int): Unit = {
    val stepX: Int = x / 10
    val stepY: Int = y / 10

    for (i <- 0 until stepX) {
      for (o <- 0 until stepY) {

        if ((i + o) % 2 == 0) {
          gameWindow.setColor(Color.RED)
          redSquare(i)(o)
        } else {
          gameWindow.setColor(Color.BLUE)
        }
        gameWindow.drawFillRect(i * stepX, o * stepY, stepX, stepY)
      }
    }
    }
prout
    // This will handle the mouse
    gameWindow.addMouseListener(new MouseAdapter() {
      override def mouseClicked(e: MouseEvent): Unit = {
        val event = e

        // Get the mouse position from the event
        val posx = event.getX
        val posy = event.getY

        println(s"Mouse position $posx - $posy")

        // Draws a circle where the mouse was during click
        gameWindow.drawFilledCircle(posx, posy, 5)
      }
    })
  }


