package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A144446 Array t(n, k) = (k*(n-1) +2-k)*t(n-1, k) + k*t(n-2, k), with t(1, k) = 1, t(2, k) = 2, read by antidiagonals.
 * @author Gregory Morse
 */
public class A144446 extends Triangle {

  /** Construct the sequence. */
  public A144446() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    Z a = Z.ONE;
    Z b = Z.TWO;
    for (int j = 2; j <= n - k; ++j) {
      final Z t = b.multiply((long) (k + 1) * (j - 1) + 2).add(a.multiply(k + 1));
      a = b;
      b = t;
    }
    return n == k ? a : b;
  }
}
