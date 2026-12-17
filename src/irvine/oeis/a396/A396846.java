package irvine.oeis.a396;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A396846 L.g.f. Sum_{n&gt;=1} a(n)*x^n/n = log(1+x + Sum_{n&gt;=2} 4*n/(4*n^2-1) * a(n)*x^n ).
 * @author Gregory Morse
 */
public class A396846 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A396846() {
    super(4);
  }
}
