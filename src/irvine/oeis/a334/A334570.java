package irvine.oeis.a334;

import irvine.oeis.gf.EgfSequence;

/**
 * A334570 E.g.f.: exp(-(x + x^2/2 + x^3/3 + x^4/4)).
 *
 * E.g.f.: exp(-(x + x^2/2 + x^3/3 + x^4/4))
 * @author Georg Fischer
 */
public class A334570 extends EgfSequence {

  /** Construct the sequence. */
  public A334570() {
    super(0, "exp((-(((x+((x^2)/2))+((x^3)/3))+((x^4)/4))))");
  }
}
