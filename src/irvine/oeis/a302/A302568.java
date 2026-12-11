package irvine.oeis.a302;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A302568 Odd numbers that are either prime or whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A302568 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302568() {
    super(1, p -> p.length() != 0 && !p.containsOne() && p.pairs(Relation.COPRIME, false, false));
  }
}
