package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A296239 a(n) = distance from n to nearest Fibonacci number.
 * @author Gregory Morse
 */
public class A296239 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN);
    while (mB.compareTo(x) < 0) {
      final Z t = mA.add(mB);
      mA = mB;
      mB = t;
    }
    return mB.subtract(x).min(x.subtract(mA));
  }
}
