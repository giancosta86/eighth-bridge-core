package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.eighthbridge.Link
import info.gianlucacosta.helios.mathutils.Numbers

case class WeightChange(
                                                   link: Link with HasWeight,
                                                   previousWeight: Weight
                                                 ) {
  override def toString: String =
    s"${Numbers.smartString(previousWeight)} -> ${Numbers.smartString(link.weight)}"
}
