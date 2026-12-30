package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159598 G.f.: A(x) = exp( Sum_{n&gt;=1} [ D^n x(1+x)/(1-x)^3 ]^n/n ), where differential operator D = x*d/dx.
 * @author Gregory Morse
 */
public class A159598 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A159598() {
    super(new LogarithmicPowerSum((k, j) -> Z.valueOf(j).pow(k + 2)));
  }
}
