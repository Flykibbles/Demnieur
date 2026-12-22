import hevs.graphics.FunGraphics

import java.awt.Color
import java.awt.event.{MouseAdapter, MouseEvent}

class ZaWarudo(x: Int, y : Int) {

  // Let's make a window
  val gameWindow : FunGraphics = new FunGraphics(x, y, "Extrême Démineur")

  var totalWindow : Array[Array[Color]] = Array.ofDim[Color](10,10)

  val stepX: Int = x / 10
  val stepY: Int = y / 10

  for(a <- 0 until x){
    for(b <- 0 until y){

    }
  }

  def fastDrawSquare(cx: Int, cy: Int): Unit = {
    for (i <- 0 until 10) {
      for (o <- 0 until 10) {

        if ((i + o) % 2 == 0) {
          gameWindow.setColor(Color.RED)
          totalWindow(i)(o) = Color.RED
        } else {
          gameWindow.setColor(Color.BLUE)
          totalWindow(i)(o) = Color.BLUE
        }
        gameWindow.drawFillRect(o * stepX, i * stepY, stepX, stepY)
      }
    }
    }

    // This will handle the mouse
    gameWindow.addMouseListener(new MouseAdapter() {
      override def mouseClicked(e: MouseEvent): Unit = {
        val event: MouseEvent = e

        // Get the mouse position from the event
        val posx = event.getX
        val posy = event.getY

        val col = posx / stepX
        val row = posy / stepY

        println(s"Colonne : $col")
        println(s"Ligne : $row")

        println(totalWindow(row)(col).toString)

        println(s"Mouse position $posx - $posy")

        // Draws a circle where the mouse was during click
        gameWindow.drawFilledCircle(posx, posy, 5)
      }
    })
  }


