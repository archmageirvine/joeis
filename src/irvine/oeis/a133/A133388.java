package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A133388 Largest integer m such that n-m^2 is a square, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A133388 extends LambdaSequence {

  /**
   * @param n number to represent
   * @return largest component of a representation as a sum of two squares, or zero
   */
  public static long largest(final long n) {
    for (long m = Functions.SQRT.l(n); m > 0 && m * m >= n - m * m; --m) {
      final long r = n - m * m;
      final long k = Functions.SQRT.l(r);
      if (k * k == r) {
        return m;
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A133388() {
    super(1, n -> Z.valueOf(largest(n)));
  }
}
