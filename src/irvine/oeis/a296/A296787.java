package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296787 Expansion of e.g.f. exp(x*arctan(x)) (even powers only).
 *
 * E.g.f.: exp(x*arctan(x)), even powers
 * @author Georg Fischer
 */
public class A296787 extends EgfSequence {

  /** Construct the sequence. */
  public A296787() {
    super(0, 2, "exp((x*atan(x)))");
  }
}
