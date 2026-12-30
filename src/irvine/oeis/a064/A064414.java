package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A064414 Numbers that divide at least one term in every Fibonacci sequence.
 * @author Sean A. Irvine
 */
public class A064414 extends Sequence1 {

  private long mN = 0;

  private boolean test(final long aStart, final long bStart) {
    long a = aStart;
    long b = bStart;
    long k = 0;
    while (++k <= 2 * mN) {
      final long t = (a + b) % mN;
      if (t == 0) {
        return true;
      }
      a = b;
      b = t;
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      boolean ok = true;
      outer:
      for (long a = 1; a * a <= mN; ++a) {
        for (long b = 1; b * b <= mN; ++b) {
          if (!test(a, b)) {
            ok = false;
            break outer;
          }
        }
      }
      if (ok) {
        return Z.valueOf(mN);
      }
    }
  }
}

