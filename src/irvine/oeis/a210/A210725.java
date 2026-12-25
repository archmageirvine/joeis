package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.LabeledForestHeights;

/**
 * A210725 Triangle read by rows: T(n,k) = number of forests of labeled rooted trees with n nodes and height at most k (n&gt;=1, 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A210725 extends BaseTriangle {
  private final LabeledForestHeights mCounts = new LabeledForestHeights(false);

  /** Construct the sequence. */
  public A210725() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.forest(n, k);
  }
}
