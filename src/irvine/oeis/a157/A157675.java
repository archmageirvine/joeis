package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A157675 G.f.: A(x) = exp( Sum_{n&gt;=1} A(2^n*x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A157675 extends Sequence0 {

  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LogarithmicPowerSum(this::coefficient));

  private Z coefficient(final int k, final int j) {
    return mA.a(j - 1).shiftLeft((long) k * (j - 1));
  }

  @Override
  public Z next() {
    return mA.next();
  }
}
