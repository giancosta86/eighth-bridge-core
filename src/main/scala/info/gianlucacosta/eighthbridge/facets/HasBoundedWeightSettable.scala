package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.eighthbridge.{Graph, Link, Vertex}
import info.gianlucacosta.helios.facets.TimestampedFacet

trait HasBoundedWeightSettable extends TimestampedFacet with HasBoundedWeight {
  private var _boundedWeight =
    BoundedWeight(
      weight =
        0,
      demand =
        0,
      capacity =
        Weight.PositiveInfinity
    )

  override def boundedWeight: BoundedWeight =
    _boundedWeight

  def setBoundedWeight(boundedWeight: BoundedWeight): this.type =
    if (boundedWeight != _boundedWeight) {
      val result =
        clone()

      result._boundedWeight =
        boundedWeight

      result
    } else
      this

  def setWeight(
                 weight: Weight,
                 demand: Option[Weight] = None,
                 capacity: Option[Weight] = None
               ): this.type =
    setBoundedWeight(
      BoundedWeight(
        weight =
          weight,
        demand =
          demand
            .getOrElse(_boundedWeight.demand),
        capacity =
          capacity
            .getOrElse(_boundedWeight.capacity)
      )
    )
}


object HasBoundedWeightSettable {
  implicit class MetricGraphExtensions[V <: Vertex, L <: Link with HasBoundedWeightSettable](self: Graph[V, L]) {
    def enforceTriangularity(): (Graph[V, L], Set[WeightChange]) = {
      var resultGraph =
        self

      var weightChanges: Set[WeightChange] =
        Set()

      resultGraph.vertexes.foreach(vi =>
        (resultGraph.vertexes - vi).foreach(vj => {
          resultGraph.getMinLinkBetween(vi, vj).foreach(ij =>
            (resultGraph.vertexes - vi - vj).foreach(vk =>
              resultGraph.getMinLinkBetween(vj, vk).foreach(jk =>
                resultGraph.getMinLinkBetween(vi, vk).foreach(ik =>
                  if (ij.weight + jk.weight < ik.weight) {
                    resultGraph
                      .getMinPathLengthBetween(vi, vk)
                      .foreach(newWeight => {
                          val updatedIk =
                            ik.setWeight(newWeight)

                          val weightChange =
                            WeightChange(updatedIk, ik.weight)

                          resultGraph =
                            resultGraph
                              .updateLink(updatedIk)

                          weightChanges +=
                            weightChange
                      })
                  }
                )
              )
            )
          )
        })
      )

      (resultGraph, weightChanges)
    }
  }
}