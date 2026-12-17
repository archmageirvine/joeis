package irvine.oeis.a397;

import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A397347 L.g.f. Sum_{n&gt;=1} a(n)*x^n/n = log(1+x + Sum_{n&gt;=2} 2*n/(2*n^2-1) * a(n)*x^n ).
 * @author Gregory Morse
 */
public class A397347 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A397347() {
    super(2);
  }
}
