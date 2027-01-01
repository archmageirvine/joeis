package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A216225 Distance between n^2 and next higher Fibonacci number.
 * @author Gregory Morse
 */
public class A216225 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN).square();
    if (x.isZero()) {
      return Z.ZERO;
    }
    while (mB.compareTo(x) < 0) {
      final Z t = mA.add(mB);
      mA = mB;
      mB = t;
    }
    return mB.subtract(x);
  }
}
