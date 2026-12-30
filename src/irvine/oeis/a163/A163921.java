package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A163921 G.f.: A(x) = exp( Sum_{n&gt;=1} A( sigma(n)*x )^n*x^n/n ).
 * @author Gregory Morse
 */
public class A163921 extends Sequence0 {

  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LogarithmicPowerSum(this::coefficient));

  private Z coefficient(final int k, final int j) {
    return mA.a(j - 1).multiply(Functions.SIGMA1.z(k).pow(j - 1));
  }

  @Override
  public Z next() {
    return mA.next();
  }
}
