package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A213515 L.g.f.: log( Sum_{n&gt;=0} A000108(n)^2*x^n ) = Sum_{n&gt;=1} a(n)*x^n/n, where A000108(n) = binomial(2*n,n)/(n+1) forms the Catalan numbers.
 * @author Gregory Morse
 */
public class A213515 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A213515() {
    super(1, (n, sum) -> Functions.CATALAN.z(n).square());
  }
}
