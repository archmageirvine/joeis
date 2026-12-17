package irvine.oeis.a059;

import irvine.oeis.gf.EgfSequence;

/**
 * A059385 Expansion of e.g.f. sinh(cosh(x)-1), (even terms only).
 *
 * E.g.f.: sinh(cosh(x)-1),, even powers
 * @author Georg Fischer
 */
public class A059385 extends EgfSequence {

  /** Construct the sequence. */
  public A059385() {
    super(0, 2, "sinh((cosh(x)-1))");
  }
}
