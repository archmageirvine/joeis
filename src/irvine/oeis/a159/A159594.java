package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159594 G.f.: A(x) = x*exp( Sum_{n&gt;=1} [ D^n A(x) ]^n/n ), where differential operator D = x*d/dx.
 * @author Gregory Morse
 */
public class A159594 extends Sequence1 {

  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LogarithmicPowerSum(this::coefficient));

  private Z coefficient(final int k, final int j) {
    return mA.a(j - 1).multiply(Z.valueOf(j).pow(k));
  }

  @Override
  public Z next() {
    return mA.next();
  }
}
