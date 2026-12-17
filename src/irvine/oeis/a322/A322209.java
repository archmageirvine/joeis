package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322209 L.g.f.: log( Product_{n&gt;=1} 1/(1 - (2^n+1)*x^n) ).
 * @author Gregory Morse
 */
public class A322209 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      sum = sum.add(Z.ONE.shiftLeft(d.intValue()).add(1).pow(mN / d.intValue()).multiply(d));
    }
    return sum;
  }
}
