package irvine.oeis.a320;

import irvine.oeis.gf.EgfSequence;

/**
 * A320352 Expansion of e.g.f. (exp(x) - 1)/(exp(x) - exp(2*x) + 1).
 *
 * E.g.f.: (1 + sinh(x) - cosh(x))/(1 - 2*sinh(x))
 * @author Georg Fischer
 */
public class A320352 extends EgfSequence {

  /** Construct the sequence. */
  public A320352() {
    super(0, "((1+sinh(x))-cosh(x))/(1-(2*sinh(x)))");
  }
}
