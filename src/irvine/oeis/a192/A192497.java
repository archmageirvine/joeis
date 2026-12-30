package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A192497 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^sigma(n), where sigma(n) = A000203(n) is the sum of divisors of n.
 * @author Gregory Morse
 */
public class A192497 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A192497() {
    super((k, s) -> RING.pow(s, Functions.SIGMA1.z(k)));
  }
}
