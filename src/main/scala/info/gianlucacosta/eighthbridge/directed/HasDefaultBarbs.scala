package info.gianlucacosta.eighthbridge.directed

import info.gianlucacosta.eighthbridge.facets.Barbs

trait HasDefaultBarbs
  extends Arc {
  override def barbs: Barbs =
    Barbs.Default
}
