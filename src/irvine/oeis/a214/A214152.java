package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A214152 Number of permutations T(n,k) in S_n containing an increasing subsequence of length k; triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A214152 extends BaseTriangle {

  private final A214015 mCounts = new A214015();

  /** Construct the sequence. */
  public A214152() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Functions.FACTORIAL.z(n).subtract(mCounts.bounded(n, k - 1));
  }
}
