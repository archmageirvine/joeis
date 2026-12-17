package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292979 Expansion of e.g.f. exp(x^4 * exp(x)).
 *
 * E.g.f.: exp(x^4 * exp(x))
 * @author Georg Fischer
 */
public class A292979 extends EgfSequence {

  /** Construct the sequence. */
  public A292979() {
    super(0, "exp(((x^4)*exp(x)))");
  }
}
