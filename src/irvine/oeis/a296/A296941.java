package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296941 Expansion of e.g.f. arcsin(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: arcsin(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296941 extends EgfSequence {

  /** Construct the sequence. */
  public A296941() {
    super(0, 2, "asin((x*tan((x/2))))");
  }
}
