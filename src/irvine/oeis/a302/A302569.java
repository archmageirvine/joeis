package irvine.oeis.a302;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A302569 Numbers that are either prime or whose prime indices are pairwise coprime. Heinz numbers of integer partitions with pairwise coprime parts.
 * @author Gregory Morse
 */
public class A302569 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302569() {
    super(1, p -> p.length() != 0 && p.pairs(Relation.COPRIME, false, false));
  }
}
