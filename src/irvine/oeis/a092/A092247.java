package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A092247 a(0)=1, a(n+1)=ceiling((1+1/n)^n*a(n)).
 * @author Gregory Morse
 */
public class A092247 extends Sequence0 {

  private long mN = -1;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 0) {
      final Z n = Z.valueOf(mN);
      final Z d = n.pow(mN);
      mA = mA.multiply(n.add(1).pow(mN)).add(d).subtract(1).divide(d);
    }
    return mA;
  }
}
