package irvine.oeis.a325;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325807 Number of ways to partition the divisors of n into complementary subsets x and y for which gcd(n-Sum(x), n-Sum(y)) = 1. (Here only distinct unordered pairs of such subsets are counted.).
 * @author Gregory Morse
 */
public class A325807 extends LambdaSequence {

  /** Construct the sequence. */
  public A325807() {
    super(1, n -> DivisorSetPartitions.coprime(n, true));
  }
}
