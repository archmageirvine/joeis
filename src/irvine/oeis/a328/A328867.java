package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328867 Heinz numbers of integer partitions in which no two distinct parts are relatively prime.
 * @author Gregory Morse
 */
public class A328867 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328867() {
    super(1, p -> p.pairs(Relation.NONCOPRIME, true, false));
  }
}
