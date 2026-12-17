package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337011 a(n) = 2^n * exp(-1/2) * Sum_{k&gt;=0} (k + 2)^n / (2^k * k!).
 *
 * E.g.f.: exp(4*x + (exp(2*x) - 1) / 2)
 * @author Georg Fischer
 */
public class A337011 extends EgfSequence {

  /** Construct the sequence. */
  public A337011() {
    super(0, "exp(((4*x)+((exp((2*x))-1)/2)))");
  }
}
