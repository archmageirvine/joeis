package irvine.oeis.a294;

import irvine.oeis.gf.EgfSequence;

/**
 * A294293 E.g.f.: exp(1/((1+x)*(1+x^2)*(1+x^3)*(1+x^4)*(1+x^5)) - 1).
 *
 * E.g.f.: exp(1/((1+x)*(1+x^2)*(1+x^3)*(1+x^4)*(1+x^5)) - 1)
 * @author Georg Fischer
 */
public class A294293 extends EgfSequence {

  /** Construct the sequence. */
  public A294293() {
    super(0, "exp(((1/(((((1+x)*(1+x^2))*(1+x^3))*(1+x^4))*(1+x^5)))-1))");
  }
}
