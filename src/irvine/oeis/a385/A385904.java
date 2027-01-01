package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a307.A307223;

/**
 * A385904 a(n) is the number of nonempty subsets of the divisors of n that sum to a perfect square.
 * @author Gregory Morse
 */
public class A385904 extends LambdaSequence {

  /** Construct the sequence. */
  public A385904() {
    super(1, n -> {
      final Z[] counts = A307223.counts(n);
      Z sum = Z.ZERO;
      for (int k = 1; (long) k * k < counts.length; ++k) {
        sum = sum.add(counts[k * k]);
      }
      return sum;
    });
  }
}
