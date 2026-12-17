package irvine.oeis.a117;

import irvine.oeis.gf.EgfSequence;

/**
 * A117437 Expansion of e.g.f.: exp(x)*sec(2*x).
 *
 * E.g.f.: exp(x)*sec(2*x)
 * @author Georg Fischer
 */
public class A117437 extends EgfSequence {

  /** Construct the sequence. */
  public A117437() {
    super(0, "exp(x)*sec((2*x))");
  }
}
