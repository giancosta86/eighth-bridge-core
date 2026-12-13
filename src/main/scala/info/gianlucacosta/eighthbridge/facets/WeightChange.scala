package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.eighthbridge.Link
import info.gianlucacosta.helios.mathutils.DoubleUtils.DoubleExtensions

case class WeightChange(
                                                   link: Link with HasWeight,
                                                   previousWeight: Weight
                                                 ) {
  override def toString: String =
    s"${previousWeight.toSmartString} -> ${link.weight.toSmartString}"
}
