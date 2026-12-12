package irvine.oeis.a304;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A304713 Squarefree numbers whose prime indices are pairwise indivisible. Heinz numbers of strict integer partitions with pairwise indivisible parts.
 * @author Gregory Morse
 */
public class A304713 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A304713() {
    super(1, p -> p.length() == p.distinct() && p.pairs(Relation.INDIVISIBLE, true, false));
  }
}
