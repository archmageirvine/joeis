package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A129265 Triangle read by rows: T(n,k) is the number of power of two divisors of n that are less than or equal to n/k.
 * @author Gregory Morse
 */
public class A129265 extends Triangle {

  /** Construct the sequence. */
  public A129265() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(1 + Math.min(Long.numberOfTrailingZeros(n + 1L), 63 - Long.numberOfLeadingZeros((n + 1L) / (k + 1L))));
  }
}
