package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296854 Expansion of e.g.f. sinh(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: sinh(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296854 extends EgfSequence {

  /** Construct the sequence. */
  public A296854() {
    super(0, 2, "sinh((x*tan((x/2))))");
  }
}
