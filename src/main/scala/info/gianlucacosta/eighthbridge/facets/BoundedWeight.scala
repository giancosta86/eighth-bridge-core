package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.helios.mathutils.DoubleUtils.DoubleExtensions

case class BoundedWeight(
                        weight: Weight,
                        demand: Weight,
                        capacity: Weight
                        ) {
  require(
    demand <= weight,
    s"It must be demand(${demand.toSmartString}) <= weight(${weight.toSmartString})"
  )

  require(
    weight <= capacity,
    s"It must be weight(${weight.toSmartString}) <= capacity(${capacity.toSmartString})"
  )

  override def toString: String =
    if (capacity < Weight.PositiveInfinity)
      s"${weight.toSmartString};${capacity.toSmartString}"
    else
      weight.toSmartString
}
