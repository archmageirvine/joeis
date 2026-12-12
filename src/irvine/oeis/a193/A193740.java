package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A193740 Triangular array:  the fusion of polynomial sequences P and Q given by p(n,x)=q(n,x) in A193738.
 * @author Gregory Morse
 */
public class A193740 extends LambdaTriangle {

  /** Construct the sequence. */
  public A193740() {
    super(0, A193740::fusion);
  }

  private static int coefficient(final int n, final int k) {
    // The A193738 row is 1, 2, ..., n, n (and [1] at n = 0).
    return Math.min(k + 1, Math.max(1, n));
  }

  private static Z fusion(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Replace each monomial x^j of p(n-1,x) with q(j+1,x).
    Z result = Z.ZERO;
    for (int j = 0; j < n && j <= k; ++j) {
      result = result.add((long) coefficient(n - 1, j) * coefficient(n - j, k - j));
    }
    return result;
  }
}
