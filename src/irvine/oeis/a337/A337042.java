package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337042 a(n) = exp(-1/6) * Sum_{k&gt;=0} (6*k - 1)^n / (6^k * k!).
 *
 * E.g.f.: exp((exp(6*x)-1)/6-x)
 * @author Georg Fischer
 */
public class A337042 extends EgfSequence {

  /** Construct the sequence. */
  public A337042() {
    super(0, "exp((((exp(((6/1)*x))-1)/(6/1))-x))");
  }
}
