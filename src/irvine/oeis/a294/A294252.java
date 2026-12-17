package irvine.oeis.a294;

import irvine.oeis.gf.EgfSequence;

/**
 * A294252 E.g.f.: exp((1+x)*(1+x^2)*(1+x^3)*(1+x^4) - 1).
 *
 * E.g.f.: exp((1+x)*(1+x^2)*(1+x^3)*(1+x^4) - 1)
 * @author Georg Fischer
 */
public class A294252 extends EgfSequence {

  /** Construct the sequence. */
  public A294252() {
    super(0, "exp((((((1+x)*(1+x^2))*(1+x^3))*(1+x^4))-1))");
  }
}
