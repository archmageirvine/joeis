package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A380976 a(0) = 0, a(1) = 1. Thereafter, a(n) = a(n-1) + a(n-2) converted to base n, read in base n+1.
 * @author Gregory Morse
 */
public class A380976 extends Sequence0 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    final Z result = mA;
    final Z base = Z.valueOf(++mN + 1);
    Z v = mA.add(mB);
    Z power = Z.ONE;
    mA = mB;
    mB = Z.ZERO;
    while (!v.isZero()) {
      final Z[] qr = v.divideAndRemainder(base);
      mB = mB.add(power.multiply(qr[1]));
      power = power.multiply(mN + 2);
      v = qr[0];
    }
    return result;
  }
}
