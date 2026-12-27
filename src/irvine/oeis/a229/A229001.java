package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.a122.A122843;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A229001 Total sum A(n,k) of the k-th powers of lengths of ascending runs in all permutations of [n]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A229001 extends BaseTriangle {

  private final A122843 mRuns = new A122843();

  /** Construct the sequence. */
  public A229001() {
    super(0, 0, 0);
  }

  Z moment(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.add(mRuns.triangleElement(n, j).multiply(Z.valueOf(j).pow(k)));
    }
    return sum;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return moment(k, n - k);
  }
}
