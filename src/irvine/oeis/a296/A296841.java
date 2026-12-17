package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296841 Expansion of e.g.f. sin(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: sin(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296841 extends EgfSequence {

  /** Construct the sequence. */
  public A296841() {
    super(0, 2, "sin((x*tan((x/2))))");
  }
}
