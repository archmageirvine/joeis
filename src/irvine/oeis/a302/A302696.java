package irvine.oeis.a302;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A302696 Numbers whose prime indices (with repetition) are pairwise coprime. Nonprime Heinz numbers of integer partitions with pairwise coprime parts.
 * @author Gregory Morse
 */
public class A302696 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302696() {
    super(1, p -> (p.length() == 0 || (p.length() > 1 || p.containsOne())) && p.pairs(Relation.COPRIME, false, false));
  }
}
