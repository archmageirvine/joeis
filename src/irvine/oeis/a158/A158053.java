package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A158053 G.f.: A(x) = exp( Sum_{n&gt;=1} (1 + 2^n*x*A(x))^n * x^n/n ).
 * @author Gregory Morse
 */
public class A158053 extends Sequence0 {

  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LogarithmicPowerSum(this::coefficient));

  private Z coefficient(final int k, final int j) {
    return j == 1 ? Z.ONE : mA.a(j - 2).shiftLeft(k);
  }

  @Override
  public Z next() {
    return mA.next();
  }
}
