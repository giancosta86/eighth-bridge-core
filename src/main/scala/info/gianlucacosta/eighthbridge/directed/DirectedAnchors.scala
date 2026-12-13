package info.gianlucacosta.eighthbridge.directed

import info.gianlucacosta.eighthbridge.{Anchors, Vertex}

class DirectedAnchors[V <: Vertex](val source: V, val target: V)
  extends Anchors[V] {

  override val first: V =
    source

  override def second: V =
    target

  override def update(updatedVertex: V): this.type =
    new DirectedAnchors[V](
      source =
        source.update(updatedVertex),
      target =
        target.update(updatedVertex)
    )
      .asInstanceOf[this.type]

  override protected def actualEquals(other: Anchors[V]): Boolean =
    toPair == other.toPair
}