package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296675 Expansion of e.g.f. 1/(1 - arcsinh(x)).
 *
 * E.g.f.: 1/(1 - arcsinh(x))
 * @author Georg Fischer
 */
public class A296675 extends EgfSequence {

  /** Construct the sequence. */
  public A296675() {
    super(0, "1/(1-asinh(x))");
  }
}
