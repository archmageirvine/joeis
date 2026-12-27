package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A195589 G.f.: x/exp( Sum_{n&gt;=1} a(n)*x^n/n ) = Sum_{n&gt;=1} moebius(n)*x^n.
 * @author Gregory Morse
 */
public class A195589 extends LogarithmicDerivative {

  /** Construct the sequence. */
  public A195589() {
    super(-1, (n, sum) -> Functions.MOBIUS.z(n + 1));
  }
}
