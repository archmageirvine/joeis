package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159597 G.f.: A(x) = exp( Sum_{n&gt;=1} [ D^n x/(1-x)^3 ]^n/n ), where differential operator D = x*d/dx.
 * @author Gregory Morse
 */
public class A159597 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A159597() {
    super(new LogarithmicPowerSum((k, j) -> Z.valueOf(j).pow(k).multiply(Functions.TRIANGULAR.z(j))));
  }
}
