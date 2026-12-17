package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337026 a(n) = (2/3) * Sum_{k&gt;=0} (2*k + 1)^n / 3^k.
 *
 * E.g.f.: 2 * exp(x) / (3 - exp(2*x))
 * @author Georg Fischer
 */
public class A337026 extends EgfSequence {

  /** Construct the sequence. */
  public A337026() {
    super(0, "(2*exp(x))/(3-exp((2*x)))");
  }
}
