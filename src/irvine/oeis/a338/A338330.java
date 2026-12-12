package irvine.oeis.a338;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A338330 Numbers that are neither a power of a prime (A000961) nor is their set of distinct prime indices pairwise coprime.
 * @author Gregory Morse
 */
public class A338330 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338330() {
    super(1, p -> p.distinct() > 1 && !p.pairs(Relation.COPRIME, true, false));
  }
}
