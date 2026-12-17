package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A159604 G.f.: A(x) = exp( Sum_{n&gt;=1} [ Sum_{k&gt;=1} sigma(n,k)*x^k ]^n/n ).
 * @author Gregory Morse
 */
public class A159604 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A159604() {
    super(new LogarithmicPowerSum((k, j) -> Functions.SIGMA.z(j, k)));
  }
}
