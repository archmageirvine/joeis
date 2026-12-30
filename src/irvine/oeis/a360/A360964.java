package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360964 Triangle T(n, k), n &gt; 0, k = 0..n-1, read by rows: T(n, k) is the least base b &gt;= 2 where the number of digits of n and k are different.
 * @author Gregory Morse
 */
public class A360964 extends LambdaTriangle {

  static int firstDifference(final int n, final int k) {
    if (k == 0) {
      return 2;
    }
    // A base distinguishes k and n precisely when a power lies in (k,n].
    final int best = k + 1;
    for (int base = 2; (long) base * base <= n && base < best; ++base) {
      long power = base;
      while (power <= k) {
        power *= base;
      }
      if (power <= n) {
        return base;
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A360964() {
    super(1, 1, 0, (n, k) -> Z.valueOf(firstDifference(n, k)));
  }
}
