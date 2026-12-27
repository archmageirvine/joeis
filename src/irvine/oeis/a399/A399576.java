package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A399576 Triangle read by rows: T(n,k) is the number of permutations of [n] with exactly k ascending runs and no ascending run of length 1; n &gt;= 0, 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A399576 extends BaseTriangle {

  /** Construct the sequence. */
  public A399576() {
    super(0, 0, 0, n -> n / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    final Z t = 2 * k < n ? get(n - 1, k).multiply(k) : Z.ZERO;
    return t.add(get(n - 1, k - 1).multiply(2L * (n + 1 - 2 * k))).add(get(n - 2, k - 1).multiply(n - 1));
  }
}
