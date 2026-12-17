package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296837 Expansion of e.g.f. log(1 + x*tan(x/2)) (even powers only).
 *
 * E.g.f.: log(1 + x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296837 extends EgfSequence {

  /** Construct the sequence. */
  public A296837() {
    super(0, 2, "log((1+(x*tan((x/2)))))");
  }
}
