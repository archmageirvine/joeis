package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004001;

/**
 * A174232 a(n) = a(n-1) - (-1)^n*n if (A004001(n) mod 3) = 1, otherwise a(n-1) + (-1)^n*n.
 * @author Gregory Morse
 */
public class A174232 extends Sequence0 {

  private final A004001 mH = new A004001();
  private int mN = -1;
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN > 1) {
      mA = mA.add(((mN & 1) == 1) == (mH.a(mN) % 3 == 1) ? mN : -mN);
    }
    return mA;
  }
}
