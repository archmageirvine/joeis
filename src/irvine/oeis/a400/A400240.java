package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A400240 Starting at x = 2, keep adding the remainder of n mod x to x, and stop when the remainder is 0; a(n) is where it stops.
 * @author Sean A. Irvine
 */
public class A400240 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    ++mN;
    long x = 2;
    while (true) {
      final long r = mN % x;
      if (r == 0) {
        return Z.valueOf(x);
      }
      x += r;
    }
  }
}
