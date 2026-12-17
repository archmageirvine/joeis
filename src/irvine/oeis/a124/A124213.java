package irvine.oeis.a124;

import irvine.oeis.gf.EgfSequence;

/**
 * A124213 Expansion of e.g.f.: exp(exp(x)/sqrt(2-exp(2*x))-1).
 *
 * E.g.f.: exp(exp(x)/sqrt(2-exp(2*x))-1)
 * @author Georg Fischer
 */
public class A124213 extends EgfSequence {

  /** Construct the sequence. */
  public A124213() {
    super(0, "exp(((exp(x)/exp((log((2-exp((2*x))))*(1/2))))-1))");
  }
}
