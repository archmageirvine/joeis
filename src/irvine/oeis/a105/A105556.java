package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.a001.A001263;
import irvine.oeis.triangle.Triangle;

/**
 * A105556 Triangle, read by rows, such that column n equals the row sums of A001263^n, which is the n-th matrix power of the Narayana triangle A001263, for n&gt;=0.
 * @author Gregory Morse
 */
public class A105556 extends Triangle {

  private final A001263 mNarayana = new A001263();

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    // T(n,k) is row n-k of the k-th matrix power applied to the all-ones vector.
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(mNarayana.a(n - k + 1, j + 1).multiply(get(j + k - 1, k - 1)));
    }
    return sum;
  }
}
