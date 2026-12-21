package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A144435 Triangle T(n, k) = (m*(n-k) + 1)*T(n-1, k-1) + (m*(k-1) + 1)*T(n-1, k) + j*T(n-2, k-1), where T(n, 1) = T(n, n) = 1, m = -1, and j = 2, read by rows.
 * @author Gregory Morse
 */
public class A144435 extends Triangle {

  private final int mM;
  private final int mJ;

  protected A144435(final int m, final int j) {
    setOffset(1);
    mM = m;
    mJ = j;
  }

  /** Construct the sequence. */
  public A144435() {
    this(-1, 2);
  }

  @Override
  public Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    return get(n - 1, k - 1).multiply((long) mM * (n - k) + 1)
      .add(get(n - 1, k).multiply((long) mM * k + 1))
      .add(get(n - 2, k - 1).multiply(mJ));
  }
}
