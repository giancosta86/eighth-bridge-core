package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.helios.facets.Facet

trait HasSelected extends Facet {
  def selected: Boolean
}
