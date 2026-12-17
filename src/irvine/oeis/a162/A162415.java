package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A162415 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = log( Sum_{n&gt;=0} x^(2^n-1) ).
 * @author Gregory Morse
 */
public class A162415 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A162415() {
    super(1, (n, sum) -> (n & (n + 1)) == 0 ? Z.ONE : Z.ZERO);
  }
}
