package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296789 Expansion of e.g.f. exp(x*arctanh(x)) (even powers only).
 *
 * E.g.f.: exp(x*arctanh(x)), even powers
 * @author Georg Fischer
 */
public class A296789 extends EgfSequence {

  /** Construct the sequence. */
  public A296789() {
    super(0, 2, "exp((x*atanh(x)))");
  }
}
