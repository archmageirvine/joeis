package irvine.oeis.a337;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A337987 Odd numbers whose distinct prime indices are pairwise coprime, where a singleton is not considered coprime unless it is (1).
 * @author Gregory Morse
 */
public class A337987 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A337987() {
    super(1, p -> !p.containsOne() && p.distinct() > 1 && p.pairs(Relation.COPRIME, true, false));
  }
}
