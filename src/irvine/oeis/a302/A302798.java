package irvine.oeis.a302;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A302798 Squarefree numbers that are prime or whose prime indices are pairwise coprime. Heinz numbers of strict integer partitions that either consist of a single part or have pairwise coprime parts.
 * @author Gregory Morse
 */
public class A302798 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A302798() {
    super(1, p -> p.length() == p.distinct() && p.pairs(Relation.COPRIME, false, false));
  }
}
