package irvine.oeis.a031;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A031286 Additive persistence: number of summations of digits needed to obtain a single digit (the additive digital root).
 * @author Sean A. Irvine
 */
public class A031286 extends Sequence0 implements DirectSequence {

  private long mN = -1;

  @Override
  public Z a(final Z n) {
    Z m = n;
    long count = 0;
    while (m.compareTo(Z.NINE) > 0) {
      m = Functions.DIGIT_SUM.z(m);
      ++count;
    }
    return Z.valueOf(count);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
