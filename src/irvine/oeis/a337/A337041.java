package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337041 a(n) = exp(-1/5) * Sum_{k&gt;=0} (5*k - 1)^n / (5^k * k!).
 *
 * E.g.f.: exp((exp(5*x)-1)/5-x)
 * @author Georg Fischer
 */
public class A337041 extends EgfSequence {

  /** Construct the sequence. */
  public A337041() {
    super(0, "exp((((exp(((5/1)*x))-1)/(5/1))-x))");
  }
}
