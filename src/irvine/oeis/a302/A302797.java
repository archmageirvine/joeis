package irvine.oeis.a302;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A302797 Squarefree numbers whose prime indices are pairwise coprime. Heinz numbers of strict integer partitions with pairwise coprime parts.
 * @author Gregory Morse
 */
public class A302797 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302797() {
    super(1, p -> p.length() == p.distinct()
      && (p.length() == 0 || (p.length() > 1 || p.containsOne())) && p.pairs(Relation.COPRIME, false, false));
  }
}
