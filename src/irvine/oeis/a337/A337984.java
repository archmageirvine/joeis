package irvine.oeis.a337;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A337984 Heinz numbers of pairwise coprime integer partitions with no 1's, where a singleton is not considered coprime.
 * @author Gregory Morse
 */
public class A337984 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A337984() {
    super(1, p -> !p.containsOne() && p.length() > 1 && p.pairs(Relation.COPRIME, false, false));
  }
}
