package irvine.oeis.a338;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A338316 Odd numbers whose distinct prime indices are pairwise coprime, where a singleton is always considered coprime.
 * @author Gregory Morse
 */
public class A338316 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338316() {
    super(1, p -> !p.containsOne() && p.pairs(Relation.COPRIME, true, false));
  }
}
