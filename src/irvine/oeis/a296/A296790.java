package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296790 Expansion of e.g.f. sec(x*sec(x)) (even powers only).
 *
 * E.g.f.: sec(x*sec(x)), even powers
 * @author Georg Fischer
 */
public class A296790 extends EgfSequence {

  /** Construct the sequence. */
  public A296790() {
    super(0, 2, "sec((x*sec(x)))");
  }
}
