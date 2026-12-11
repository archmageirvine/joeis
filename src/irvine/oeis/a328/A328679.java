package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.oeis.PrimeIndexFilter;

/**
 * A328679 Heinz numbers of integer partitions with no two distinct parts relatively prime, but with no divisor in common to all of the parts.
 * @author Gregory Morse
 */
public class A328679 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A328679() {
    super(1, p -> p.value().bitCount() == 1 || p.distinct() > 1 && p.gcd(0).isOne() && p.pairs(Relation.NONCOPRIME, true, false));
  }
}
