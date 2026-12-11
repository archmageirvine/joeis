package irvine.oeis.a329;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A329366 Numbers whose distinct prime indices are pairwise indivisible (stable) and pairwise non-relatively prime (intersecting).
 * @author Gregory Morse
 */
public class A329366 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A329366() {
    super(1, p -> p.pairs(Relation.INDIVISIBLE, true, false) && p.pairs(Relation.NONCOPRIME, true, false));
  }
}
