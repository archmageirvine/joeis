package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A102370 "Sloping binary numbers": write numbers in binary under each other (right-justified), read diagonals in upward direction, convert to decimal.
 * @author Georg Fischer
 */
public class A102370 extends Sequence0 implements DirectSequence {

  private int mN = -1;

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z a(final Z n) {
    Z sum = n;
    for (int k = 1; ; ++k) {
      final Z power = Z.ONE.shiftLeft(k);
      final Z t = n.add(k);
      if (power.compareTo(t) > 0) {
        return sum;
      }
      if (t.mod(power).isZero()) {
        sum = sum.add(power);
      }
    }
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}

