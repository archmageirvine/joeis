package irvine.oeis.a117;

import irvine.oeis.gf.EgfSequence;

/**
 * A117443 Expansion of e.g.f.: exp(x)/(cos(x) + sin(x)).
 *
 * E.g.f.: exp(x)/(cos(x) + sin(x))
 * @author Georg Fischer
 */
public class A117443 extends EgfSequence {

  /** Construct the sequence. */
  public A117443() {
    super(0, "exp(x)/(cos(x)+sin(x))");
  }
}
