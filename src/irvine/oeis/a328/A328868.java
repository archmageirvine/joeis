package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328868 Heinz numbers of integer partitions with no two (not necessarily distinct) parts relatively prime, but with no divisor in common to all of the parts.
 * @author Gregory Morse
 */
public class A328868 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328868() {
    super(1, p -> p.distinct() > 1 && p.gcd(0).isOne() && p.pairs(Relation.NONCOPRIME, false, false));
  }
}
