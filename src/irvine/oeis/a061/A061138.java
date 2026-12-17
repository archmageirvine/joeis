package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061138 Number of degree-n odd permutations of order exactly 4.
 *
 * E.g.f.: - 1/2*exp(x + 1/2*x^2) + 1/2*exp(x - 1/2*x^2) + 1/2*exp(x + 1/2*x^2 + 1/4*x^4) - 1/2*exp(x - 1/2*x^2 - 1/4*x^4)
 * @author Georg Fischer
 */
public class A061138 extends EgfSequence {

  /** Construct the sequence. */
  public A061138() {
    super(0, "(((-((1/2)*exp((x+((1/2)*(x^2))))))+((1/2)*exp((x-((1/2)*(x^2))))))+((1/2)*exp(((x+((1/2)*(x^2)))+((1/4)*(x^4))))))-((1/2)*exp(((x-((1/2)*(x^2)))-((1/4)*(x^4)))))");
  }
}
