package irvine.oeis.a123;

import irvine.oeis.gf.EgfSequence;

/**
 * A123750 Number of distinct resistances possible with at most n arbitrary resistors connected in series or in parallel.
 *
 * E.g.f.: exp(x)*(-2*exp(x) + exp(x)*x + 2)/(-2 + exp(x))
 * @author Georg Fischer
 */
public class A123750 extends EgfSequence {

  /** Construct the sequence. */
  public A123750() {
    super(1, "(exp(x)*(((-(2*exp(x)))+(exp(x)*x))+2))/((-2)+exp(x))");
  }
}
