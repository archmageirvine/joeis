package irvine.oeis.a060;

import irvine.oeis.gf.EgfSequence;

/**
 * A060905 Expansion of e.g.f. exp(x*exp(x) + 1/2*x^2*exp(x)^2).
 *
 * E.g.f.: exp(x*exp(x)+1/2*x^2*exp(x)^2)
 * @author Georg Fischer
 */
public class A060905 extends EgfSequence {

  /** Construct the sequence. */
  public A060905() {
    super(0, "exp(((x*exp(x))+(((1/2)*x^2)*(exp(x)^2))))");
  }
}
