package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329739 Number of compositions of n whose run-lengths are all different.
 * @author Gregory Morse
 */
public class A329739 extends Sequence0 {

  private int mN = -1;

  private Z count(final int n, final int last, final boolean[] used) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int len = 1; len <= n; ++len) {
      if (!used[len]) {
        used[len] = true;
        for (int k = 1; k <= n / len; ++k) {
          if (k != last) {
            total = total.add(count(n - k * len, k, used));
          }
        }
        used[len] = false;
      }
    }
    return total;
  }

  @Override
  public Z next() {
    return count(++mN, 0, new boolean[mN + 1]);
  }
}
