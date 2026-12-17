package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337010 a(n) = exp(-1/2) * Sum_{k&gt;=0} (2*k + 3)^n / (2^k * k!).
 *
 * E.g.f.: exp(3*x + (exp(2*x) - 1) / 2)
 * @author Georg Fischer
 */
public class A337010 extends EgfSequence {

  /** Construct the sequence. */
  public A337010() {
    super(0, "exp(((3*x)+((exp((2*x))-1)/2)))");
  }
}
