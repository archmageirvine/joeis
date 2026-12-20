package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A287116 Nonsquare integers that cannot be represented in the form 4M-d, where (a*b)|M and d|(a+b) for some positive integers a,b.
 * @author Georg Fischer
 */
public class A287116 extends Sequence1 {

  private long mN = 0;

  private boolean is(final long n) {
    // d <= a+b <= 2ab, so 2ab <= n and d is fixed by n modulo 4ab.
    for (long a = 1; a <= n / 2 / a; ++a) {
      for (long b = a; b <= n / 2 / a; ++b) {
        final long step = Math.multiplyExact(4L, a * b);
        final long d = step - n % step;
        if ((a + b) % d == 0) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = Z.valueOf(++mN);
      if (!n.isSquare() && is(mN)) {
        return n;
      }
    }
  }
}
