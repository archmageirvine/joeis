package irvine.oeis.a304;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A304711 Heinz numbers of integer partitions whose distinct parts are pairwise coprime.
 * @author Gregory Morse
 */
public class A304711 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A304711() {
    super(1, p -> p.length() != 0 && (p.distinct() > 1 || p.containsOne()) && p.pairs(Relation.COPRIME, true, false));
  }
}
