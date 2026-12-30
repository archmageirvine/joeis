package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A401281 Triangle read by rows: T(n,k) is the number of n X k binary matrices with all column sums 2 and row sums at most 2.
 * @author Gregory Morse
 */
public class A401281 extends Triangle {

  // Mark the n-k path components by x and edges by t. After division
  // by n! k! the generating function is H(t)*exp(x*(2-t)/(2-2t)),
  // where H(t) = exp(-t/2)/sqrt(1-t) counts unions of cycles.
  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    if (n == k) {
      // 2(1-t) H'(t) = t H(t).
      return get(n - 1, k - 1).multiply(n).multiply(n - 1)
        .add(get(n - 2, k - 2).multiply(n).multiply(n - 1).multiply(n - 1).divide2());
    }
    // Differentiate with respect to x.
    return get(n - 1, k - 1).multiply(n).multiply(k)
      .add(get(n - 1, k).multiply(n).subtract(get(n - 2, k - 1).multiply(n).multiply(n - 1).multiply(k).divide2()).divide(n - k));
  }
}
