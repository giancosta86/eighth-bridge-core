package info.gianlucacosta.eighthbridge.facets

trait HasBoundedWeight extends HasWeight {
  def boundedWeight: BoundedWeight

  override def weight: Weight =
    boundedWeight.weight

  def demand: Weight =
    boundedWeight.demand

  def capacity: Weight =
    boundedWeight.capacity

  override def toString: String =
    boundedWeight.toString
}
