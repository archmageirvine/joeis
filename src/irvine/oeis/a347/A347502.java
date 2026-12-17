package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347502 Number of dominating sets in the n-cycle complement graph.
 *
 * E.g.f.: exp(2*x) + x^4/12 - exp(x)*(1 + 2*x)
 * @author Georg Fischer
 */
public class A347502 extends EgfSequence {

  /** Construct the sequence. */
  public A347502() {
    super(0, "(exp((2*x))+((x^4)/(12)))-(exp(x)*(1+(2*x)))");
  }
}
