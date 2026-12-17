package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337040 a(n) = exp(-1/4) * Sum_{k&gt;=0} (4*k - 1)^n / (4^k * k!).
 *
 * E.g.f.: exp((exp(4*x)-1)/4-x)
 * @author Georg Fischer
 */
public class A337040 extends EgfSequence {

  /** Construct the sequence. */
  public A337040() {
    super(0, "exp((((exp(((4/1)*x))-1)/(4/1))-x))");
  }
}
