package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A192890 Expansion of g.f.: exp( Sum_{n&gt;=1} 2^n*(Sum_{d|n} d*x^d)^n/n ).
 * @author Gregory Morse
 */
public class A192890 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A192890() {
    super(new LogarithmicPowerSum((k, j) -> k % j == 0 ? Z.valueOf(2L * j) : Z.ZERO));
  }
}
