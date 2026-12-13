package info.gianlucacosta.eighthbridge.directed

trait HasDefaultBarbs
  extends HasBarbs {
  override def barbs: Barbs =
    Barbs.Default
}
