package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A261139 S'_t(n) is the number of set partitions of {1,2,...,t} into exactly n parts such that no part contains both 1 and t or both i and i+1 for some i with 1 &lt;= i &lt; t; triangle S'_t(n), t &gt;= 0, 0 &lt;= n &lt;= t, read by rows.
 * @author Gregory Morse
 */
public class A261139 extends Triangle {

  /** Construct the sequence. */
  public A261139() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k < 2) {
      return Z.ZERO;
    }
    if (k == 2) {
      return (n & 1) == 0 ? Z.ONE : Z.ZERO;
    }
    return get(n - 1, k - 1).add(get(n - 1, k).multiply(k - 1));
  }
}
