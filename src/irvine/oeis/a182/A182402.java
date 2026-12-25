package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A182402 Total number of digits in n-th row of a triangle formed by the positive integers.
 * @author Gregory Morse
 */
public class A182402 extends Sequence1 {

  private Z mLast = Z.ZERO;
  private long mN = 0;

  @Override
  public Z next() {
    final Z lo = mLast.add(1);
    mLast = mLast.add(++mN);
    Z count = Z.ZERO;
    for (Z p = Z.ONE; p.compareTo(mLast) <= 0; p = p.multiply(10)) {
      count = count.add(mLast.subtract(lo.max(p)).add(1));
    }
    return count;
  }
}
