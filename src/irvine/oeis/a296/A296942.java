package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296942 Expansion of e.g.f. arcsinh(x*tan(x/2)) (even powers only).
 *
 * E.g.f.: arcsinh(x*tan(x/2)), even powers
 * @author Georg Fischer
 */
public class A296942 extends EgfSequence {

  /** Construct the sequence. */
  public A296942() {
    super(0, 2, "asinh((x*tan((x/2))))");
  }
}
