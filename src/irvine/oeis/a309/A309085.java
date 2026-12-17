package irvine.oeis.a309;

import irvine.oeis.gf.EgfSequence;

/**
 * A309085 a(n) = exp(4) * Sum_{k&gt;=0} (-4)^k*k^n/k!.
 *
 * E.g.f.: exp(4*(1 - exp(x)))
 * @author Georg Fischer
 */
public class A309085 extends EgfSequence {

  /** Construct the sequence. */
  public A309085() {
    super(0, "exp((4*(1-exp(x))))");
  }
}
