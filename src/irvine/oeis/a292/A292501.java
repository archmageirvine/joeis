package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A292501 G.f.: exp( Sum_{n&gt;=1} [ Sum_{k&gt;=1} (2*k-1)^n * x^k ]^n * (1-x)^n / n ).
 * @author Gregory Morse
 */
public class A292501 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A292501() {
    super(new LogarithmicPowerSum((k, j) -> Z.valueOf(2L * j - 1).pow(k).subtract(j == 1 ? Z.ZERO : Z.valueOf(2L * j - 3).pow(k))));
  }
}
