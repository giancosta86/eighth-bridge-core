package info.gianlucacosta.eighthbridge.undirected

import info.gianlucacosta.eighthbridge.facets.HasName
import info.gianlucacosta.eighthbridge.{Anchors, Vertex}
import info.gianlucacosta.helios.reflection._

import info.gianlucacosta.helios.reflection.AnyRefUtils._

class UndirectedAnchors[V <: Vertex](oneVertex: V, anotherVertex: V)
  extends Anchors[V] {

  private val (_first, _second): (V, V) = {
    oneVertex.safeAs[HasName].flatMap(namedOneVertex => {
      anotherVertex.safeAs[HasName].map(namedAnotherVertex => {
        if (namedOneVertex.name < namedAnotherVertex.name)
          (oneVertex, anotherVertex)
        else
          (anotherVertex, oneVertex)
      })
    }).getOrElse(
      if (oneVertex.id < anotherVertex.id)
        (oneVertex, anotherVertex)
      else
        (anotherVertex, oneVertex)
    )
  }

  override def first: V =
    _first

  override def second: V =
    _second

  override def update(updatedVertex: V): this.type =
    new UndirectedAnchors[V](
      oneVertex =
        oneVertex
          .update(updatedVertex),
      anotherVertex =
        anotherVertex
          .update(updatedVertex)
    )
      .asInstanceOf[this.type]

  override protected def actualEquals(other: Anchors[V]): Boolean =
    toSet == other.toSet
}