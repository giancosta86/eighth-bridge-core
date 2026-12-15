package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.helios.facets.TimestampedFacet

trait HasSelectedSettable extends TimestampedFacet with HasSelected {
  //TODO! Make this persistent?
  @transient
  private var _selected: Boolean =
    false

  override def selected: Boolean =
    _selected

  def setSelected(selected: Boolean): this.type =
    if (selected != _selected) {
      val result =
        clone()

      result._selected =
        selected

      result
    } else
      this
}
