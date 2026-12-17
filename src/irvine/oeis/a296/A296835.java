package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296835 Expansion of e.g.f. exp(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: exp(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296835 extends EgfSequence {

  /** Construct the sequence. */
  public A296835() {
    super(0, 2, "exp((x*tan((x/2))))");
  }
}
