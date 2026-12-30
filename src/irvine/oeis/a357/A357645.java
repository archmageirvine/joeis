package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.a345.A345197;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A357645 Triangle read by rows where T(n,k) is the number of integer compositions of n with half-alternating sum k, where k ranges from -n to n in steps of 2.
 * @author Gregory Morse
 */
public class A357645 extends BaseTriangle {

  private final boolean mSkew;

  protected A357645(final boolean skew) {
    mSkew = skew;
  }

  /** Construct the sequence. */
  public A357645() {
    this(false);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Count positive slots in complete blocks and the final prefix of ++-- or +--+.
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      final int p = 2 * (j / 4) + Math.min(j % 4, mSkew ? 1 : 2);
      sum = sum.add(A345197.compositions(k, p).multiply(A345197.compositions(n - k, j - p)));
    }
    return sum;
  }
}
