package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A172520 Triangle in which row n gives the number of divisors of numbers in the range n to n+k for k=0..n-1.
 * @author Gregory Morse
 */
public class A172520 extends Triangle {

  /** Construct the sequence. */
  public A172520() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    final long end = (long) n + k + 1;
    long count = 0;
    for (long d = 1; d <= end; ++d) {
      // d occurs if the interval [n+1, end] contains a multiple of d.
      if (end / d > n / d) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
