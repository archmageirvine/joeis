package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296856 Expansion of e.g.f. cosh(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: cosh(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296856 extends EgfSequence {

  /** Construct the sequence. */
  public A296856() {
    super(0, 2, "cosh((x*tan((x/2))))");
  }
}
