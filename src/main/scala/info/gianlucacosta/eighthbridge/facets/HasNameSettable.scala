package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.helios.facets.TimestampedFacet

trait HasNameSettable extends TimestampedFacet with HasName {
  private var _name: String =
    ""

  override def name: String =
    _name

  def setName(name: String): this.type = {
    if (name != _name) {
      val result =
        clone()

      result._name =
        name

      result
    } else
      this
  }
}
