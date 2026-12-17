package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296839 Expansion of e.g.f. tan(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: tan(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296839 extends EgfSequence {

  /** Construct the sequence. */
  public A296839() {
    super(0, 2, "tan((x*tan((x/2))))");
  }
}
