package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337038 a(n) = exp(-1/2) * Sum_{k&gt;=0} (2*k - 1)^n / (2^k * k!).
 *
 * E.g.f.: exp((exp(2*x)-1)/2-x)
 * @author Georg Fischer
 */
public class A337038 extends EgfSequence {

  /** Construct the sequence. */
  public A337038() {
    super(0, "exp((((exp(((2/1)*x))-1)/(2/1))-x))");
  }
}
