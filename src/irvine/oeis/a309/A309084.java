package irvine.oeis.a309;

import irvine.oeis.gf.EgfSequence;

/**
 * A309084 a(n) = exp(3) * Sum_{k&gt;=0} (-3)^k*k^n/k!.
 *
 * E.g.f.: exp(3*(1 - exp(x)))
 * @author Georg Fischer
 */
public class A309084 extends EgfSequence {

  /** Construct the sequence. */
  public A309084() {
    super(0, "exp((3*(1-exp(x))))");
  }
}
