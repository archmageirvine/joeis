package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346417 E.g.f.: exp(exp(2*(exp(x) - 1)) - 1).
 *
 * E.g.f.: exp(exp(2*(exp(x) - 1)) - 1)
 * @author Georg Fischer
 */
public class A346417 extends EgfSequence {

  /** Construct the sequence. */
  public A346417() {
    super(0, "exp((exp((2*(exp(x)-1)))-1))");
  }
}
