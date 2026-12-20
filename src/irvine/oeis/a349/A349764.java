package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastFourPowerSum;
import irvine.oeis.LimitedSumOfPrimePowersSequence;

/**
 * A349764 a(n) is the smallest number which can be represented as the sum of n distinct n-th powers of primes in exactly n ways.
 * @author Georg Fischer
 */
public class A349764 extends LambdaSequence {

  /** Construct the sequence. */
  public A349764() {
    super(1, n -> {
      final int k = Math.toIntExact(n);
      // Avoid retaining millions of pending sums for the four-prime case.
      return k == 4 ? LeastFourPowerSum.least(Functions.PRIME::l, k, k)
        : new LimitedSumOfPrimePowersSequence(k, k, k, true, true).next();
    });
  }
}
