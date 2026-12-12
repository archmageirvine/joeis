package irvine.oeis.a325;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325806 Number of ways to partition the divisors of n into two complementary sets whose sums are relatively prime. (Here only distinct unordered pairs of such subsets are counted.).
 * @author Gregory Morse
 */
public class A325806 extends LambdaSequence {

  /** Construct the sequence. */
  public A325806() {
    super(1, n -> DivisorSetPartitions.coprime(n, false));
  }
}
