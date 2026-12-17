package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296623 Expansion of e.g.f. log(1 + arctan(x)*arctanh(x)) (even powers only).
 *
 * E.g.f.: log(1 + arctan(x)*arctanh(x)), even powers
 * @author Georg Fischer
 */
public class A296623 extends EgfSequence {

  /** Construct the sequence. */
  public A296623() {
    super(0, 2, "log((1+(atan(x)*atanh(x))))");
  }
}
