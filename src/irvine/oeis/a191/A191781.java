package irvine.oeis.a191;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A191781 Triangle read by rows: T(n,k) is the number of length-n left factors of Dyck paths having length of the first ascent equal to k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A191781 extends Triangle {

  /** Construct the sequence. */
  public A191781() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    // After the first down step the height is k, with n-k-1 steps left.
    Z sum = Z.ZERO;
    for (int j = Math.max(0, (n - 2 * k) / 2); j <= n / 2; ++j) {
      sum = sum.add(Binomial.binomial(n - k - 1, j));
    }
    return sum;
  }
}
