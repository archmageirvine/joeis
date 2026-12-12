package irvine.oeis.a338;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A338318 Composite numbers whose prime indices are pairwise intersecting (non-coprime).
 * @author Gregory Morse
 */
public class A338318 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338318() {
    super(1, p -> p.length() > 1 && p.pairs(Relation.NONCOPRIME, false, false));
  }
}
