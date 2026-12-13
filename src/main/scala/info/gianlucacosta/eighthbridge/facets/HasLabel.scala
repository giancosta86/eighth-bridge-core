package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.helios.facets.Facet

trait HasLabel extends Facet {
  def label: String

  override def toString: String =
    label
}
