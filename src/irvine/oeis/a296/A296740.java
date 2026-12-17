package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296740 Expansion of e.g.f. sec(x*cosh(x)) (even powers only).
 *
 * E.g.f.: sec(x*cosh(x)), even powers
 * @author Georg Fischer
 */
public class A296740 extends EgfSequence {

  /** Construct the sequence. */
  public A296740() {
    super(0, 2, "sec((x*cosh(x)))");
  }
}
