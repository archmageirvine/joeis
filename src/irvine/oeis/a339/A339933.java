package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339933 Number of partitions of n into two parts with the same sum of divisors.
 * @author Gregory Morse
 */
public class A339933 extends LambdaSequence {

  private static long count(final long n) {
    long result = 0;
    for (long k = 1; k <= n / 2; ++k) {
      if (Functions.SIGMA1.l(k) == Functions.SIGMA1.l(n - k)) {
        ++result;
      }
    }
    return result;
  }

  /** Construct the sequence. */
  public A339933() {
    super(1, n -> Z.valueOf(count(n)));
  }
}
