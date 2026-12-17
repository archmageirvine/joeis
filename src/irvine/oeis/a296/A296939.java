package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296939 Expansion of e.g.f. sec(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: sec(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296939 extends EgfSequence {

  /** Construct the sequence. */
  public A296939() {
    super(0, 2, "sec((x*tan((x/2))))");
  }
}
