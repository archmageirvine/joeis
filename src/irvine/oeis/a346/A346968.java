package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346968 E.g.f.: 1 / (2 - exp(x + x^2/2)).
 *
 * E.g.f.: 1 / (2 - exp(x + x^2/2))
 * @author Georg Fischer
 */
public class A346968 extends EgfSequence {

  /** Construct the sequence. */
  public A346968() {
    super(0, "1/(2-exp((x+((x^2)/2))))");
  }
}
