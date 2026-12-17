package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A303073 L.g.f.: log(1 + Sum_{k&gt;=1} prime(k)*x^k) = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A303073 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A303073() {
    super(1, (n, sum) -> Functions.PRIME.z(n));
  }
}
