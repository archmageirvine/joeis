package irvine.oeis.a379;

import irvine.oeis.DivisorBisection;
import irvine.oeis.LambdaSequence;

/**
 * A379505 a(n) is the number of ways of partitioning the divisors of n into two disjoint sets with equal sum, when an extra 1-divisor is added to the divisor set, and the two 1-divisors are considered indistinguishable.
 * @author Gregory Morse
 */
public class A379505 extends LambdaSequence {

  /** Construct the sequence. */
  public A379505() {
    super(1, n -> DivisorBisection.withExtraOne(n, false));
  }
}
