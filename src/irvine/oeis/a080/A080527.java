package irvine.oeis.a080;

import irvine.oeis.gf.EgfSequence;

/**
 * A080527 Expansion of e.g.f. exp(3*cosh(x))/e^3 (even powers only).
 *
 * E.g.f.: exp(3*cosh(x)-3), even powers
 * @author Georg Fischer
 */
public class A080527 extends EgfSequence {

  /** Construct the sequence. */
  public A080527() {
    super(0, 2, "exp(((3*cosh(x))-3))");
  }
}
