package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A113897 Triangle read by rows: number of simsun n-permutations with k descents.
 * @author Gregory Morse
 */
public class A113897 extends BaseTriangle {

  /** Construct the sequence. */
  public A113897() {
    super(1, 0, 0, n -> (n + 1) / 2 + 1);
    hasRAM(false);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    final Z same = 2 * k <= n ? get(n - 1, k).multiply(k + 1) : Z.ZERO;
    return same.add(get(n - 1, k - 1).multiply(n + 2 - 2L * k));
  }
}
