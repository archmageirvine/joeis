package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A110279 A floretion-generated sequence calculated using the same rules given for A108618 with initial seed x = + .5'i + .5'ii' + .5'ij' + .5'ik'; version: "tes".
 * @author Gregory Morse
 */
public class A110279 extends Sequence0 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private Z mC = Z.ZERO;
  private Z mD = Z.ONE;

  protected Z select(final Z a, final Z b, final Z c, final Z d) {
    return a;
  }

  private static int fraction(final Z t) {
    return t.isOdd() ? t.signum() : 0;
  }

  @Override
  public Z next() {
    // Write 2y = a + bi + cu + diu, where i and u commute,
    // i^2 = -1 and u is the sum of the three right units (u^2 = -3).
    final Z res = select(mA, mB, mC, mD);
    final Z a = mD.multiply(3).subtract(mB).divide2();
    final Z b = mA.subtract(mC.multiply(3)).divide2();
    final Z c = mB.add(mD).negate().divide2();
    final Z d = mA.add(mC).divide2();
    mA = a.add(fraction(a) + fraction(b) + 3 * (fraction(c) + fraction(d)));
    mB = b.add(1);
    mC = c;
    mD = d.add(1);
    return res;
  }
}
