package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296462 Expansion of e.g.f. arcsin(x)*arctanh(x) (even powers only).
 *
 * E.g.f.: arcsin(x)*arctanh(x), even powers
 * @author Georg Fischer
 */
public class A296462 extends EgfSequence {

  /** Construct the sequence. */
  public A296462() {
    super(0, 2, "asin(x)*atanh(x)");
  }
}
