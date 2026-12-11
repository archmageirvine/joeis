package irvine.oeis.a316;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A316476 Stable numbers. Numbers whose distinct prime indices are pairwise indivisible.
 * @author Gregory Morse
 */
public class A316476 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A316476() {
    super(1, p -> p.pairs(Relation.INDIVISIBLE, true, false));
  }
}
