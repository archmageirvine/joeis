package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence1;

/**
 * A143044 A nonsense sequence.
 * @author Gregory Morse
 */
public class A143044 extends Sequence1 {

  private int mN = -1;
  private Zi mX = Zi.ONE;
  private Zi mY = Zi.ONE;

  protected Z component(final Zi z) {
    return z.re();
  }

  @Override
  public Z next() {
    // The published program takes the index modulo 7, excluding matrix 7.
    if (++mN > 0) {
      final int r = mN % 7;
      final Zi a = mX.subtract(Zi.I.multiply(mY));
      final Zi b = Zi.I.multiply(mX).negate();
      mX = new Zi[] {b.negate(), a, a.negate(), b}[r % 4];
      mY = a.add(b).negate();
      if (r >= 4) {
        mX = mX.multiply(Zi.I);
        mY = mY.multiply(Zi.I);
      }
    }
    return component(mX);
  }
}
