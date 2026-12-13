package info.gianlucacosta.eighthbridge.directed

trait HasDefaultBarbs
  extends Arc {
  override def barbs: Barbs =
    Barbs.Default
}
