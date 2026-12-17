package irvine.oeis.a297;

import irvine.oeis.gf.EgfSequence;

/**
 * A297010 Expansion of e.g.f. arcsinh(x*exp(x)).
 *
 * E.g.f.: arcsinh(x*exp(x))
 * @author Georg Fischer
 */
public class A297010 extends EgfSequence {

  /** Construct the sequence. */
  public A297010() {
    super(0, "asinh((x*exp(x)))");
  }
}
