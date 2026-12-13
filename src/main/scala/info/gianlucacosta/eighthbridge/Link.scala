package info.gianlucacosta.eighthbridge

import info.gianlucacosta.helios.entities.IntBasedEntity

trait Link extends IntBasedEntity

object Link {
  implicit class LinkExtensions[L <: Link](self: L) {
    def toAnchorString(graph: Graph[_ <: Vertex, L]): String =
        graph
          .getAnchors(self)
          .get
          .toString
  }

  implicit class LinkListExtensions[L <: Link](self: List[L]) {
    def toAnchorStrings(graph: Graph[_ <: Vertex, L]): List[String] =
      self
        .map(_.toAnchorString(graph))
  }

  implicit class LinkSetExtensions[L <: Link](self: Set[L]) {
    def toAnchorStrings(graph: Graph[_ <: Vertex, L]): Set[String] =
      self
        .map(_.toAnchorString(graph))
  }
}


