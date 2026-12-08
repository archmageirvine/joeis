package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.SuccessionRunCounts;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A398328 Irregular triangle read by rows: T(n,k) is the number of permutations p of [n] having exactly k runs of consecutive integers in either direction (n &gt;= 0, 0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A398328 extends BaseTriangle {
  private final SuccessionRunCounts mCounts = new SuccessionRunCounts(Integer.MAX_VALUE);

  /** Construct the triangle. */
  public A398328() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k);
  }
}
