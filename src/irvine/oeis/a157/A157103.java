package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A157103 Array A(n, k) = Fibonacci(n+1, k), with A(n, 0) = A(n, n) = 1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A157103 extends Triangle {

  @Override
  public Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    Z a = Z.ZERO;
    Z b = Z.ONE;
    for (int j = k; j < n; ++j) {
      final Z t = b.multiply(k).add(a);
      a = b;
      b = t;
    }
    return b;
  }
}
