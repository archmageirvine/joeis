package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296622 Expansion of e.g.f. log(1 + arcsin(x)*arcsinh(x)) (even powers only).
 *
 * E.g.f.: log(1 + arcsin(x)*arcsinh(x)), even powers
 * @author Georg Fischer
 */
public class A296622 extends EgfSequence {

  /** Construct the sequence. */
  public A296622() {
    super(0, 2, "log((1+(asin(x)*asinh(x))))");
  }
}
