package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000161;

/**
 * A350860 Number of ways to write n as w^4 + (x^4 + y^2 + z^2)/81, where w,x,y,z are nonnegative integers with y &lt;= z.
 * @author Gregory Morse
 */
public class A350860 extends Sequence0 {

  private final DirectSequence mPairs = DirectSequence.create(0, new A000161());
  private long mN = -1;

  @Override
  public Z next() {
    final long target = 81 * ++mN;
    Z sum = Z.ZERO;
    for (long w = 0; w * w * w * w <= mN; ++w) {
      final long r = target - 81 * w * w * w * w;
      for (long x = 0; x * x * x * x <= r; ++x) {
        sum = sum.add(mPairs.a(r - x * x * x * x));
      }
    }
    return sum;
  }
}
