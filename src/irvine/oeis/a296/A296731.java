package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296731 Expansion of e.g.f. sec(x*cos(x)) (even powers only).
 *
 * E.g.f.: sec(x*cos(x)), even powers
 * @author Georg Fischer
 */
public class A296731 extends EgfSequence {

  /** Construct the sequence. */
  public A296731() {
    super(0, 2, "sec((x*cos(x)))");
  }
}
