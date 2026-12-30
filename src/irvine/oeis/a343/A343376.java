package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A343376 a(0) = 0, a(1) = 1. For n &gt;= 2, a(n) = a(n-1)/(n-1) if n-1 divides a(n-1); otherwise, a(n) = a(n-1) + a(n-2).
 * @author Gregory Morse
 */
public class A343376 extends Sequence0 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    final Z t = mA;
    mA = mB;
    mB = mB.mod(++mN) == 0 ? mB.divide(mN) : t.add(mB);
    return t;
  }
}
