package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337039 a(n) = exp(-1/3) * Sum_{k&gt;=0} (3*k - 1)^n / (3^k * k!).
 *
 * E.g.f.: exp((exp(3*x)-1)/3-x)
 * @author Georg Fischer
 */
public class A337039 extends EgfSequence {

  /** Construct the sequence. */
  public A337039() {
    super(0, "exp((((exp(((3/1)*x))-1)/(3/1))-x))");
  }
}
