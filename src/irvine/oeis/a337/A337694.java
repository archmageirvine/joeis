package irvine.oeis.a337;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A337694 Numbers with no two relatively prime prime indices.
 * @author Gregory Morse
 */
public class A337694 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A337694() {
    super(1, p -> p.pairs(Relation.NONCOPRIME, false, false));
  }
}
