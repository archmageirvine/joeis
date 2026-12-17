package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296940 Expansion of e.g.f. sech(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: sech(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296940 extends EgfSequence {

  /** Construct the sequence. */
  public A296940() {
    super(0, 2, "sech((x*tan((x/2))))");
  }
}
