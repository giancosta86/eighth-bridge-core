package info.gianlucacosta.eighthbridge.facets

import info.gianlucacosta.eighthbridge.Link
import info.gianlucacosta.helios.facets.Facet

trait HasBarbs extends Link with Facet {
  def barbs: Barbs
}
