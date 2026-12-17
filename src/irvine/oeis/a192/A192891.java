package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A192891 Expansion of g.f.: exp( Sum_{n&gt;=1} 3^n*(Sum_{d|n} d*x^d)^n/n ).
 * @author Gregory Morse
 */
public class A192891 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A192891() {
    super(new LogarithmicPowerSum((k, j) -> k % j == 0 ? Z.valueOf(3L * j) : Z.ZERO));
  }
}
