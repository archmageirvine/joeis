package irvine.oeis.a294;

import irvine.oeis.gf.EgfSequence;

/**
 * A294214 E.g.f.: exp(1/((1-x)*(1-x^2)*(1-x^3)) - 1).
 *
 * E.g.f.: exp(1/((1-x)*(1-x^2)*(1-x^3)) - 1)
 * @author Georg Fischer
 */
public class A294214 extends EgfSequence {

  /** Construct the sequence. */
  public A294214() {
    super(0, "exp(((1/(((1-x)*(1-x^2))*(1-x^3)))-1))");
  }
}
