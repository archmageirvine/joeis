package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296842 Expansion of e.g.f. cos(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: cos(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296842 extends EgfSequence {

  /** Construct the sequence. */
  public A296842() {
    super(0, 2, "cos((x*tan((x/2))))");
  }
}
