package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296676 Expansion of e.g.f. 1/(1 - arctanh(x)).
 *
 * E.g.f.: 1/(1 + (log(1 - x) - log(1 + x))/2)
 * @author Georg Fischer
 */
public class A296676 extends EgfSequence {

  /** Construct the sequence. */
  public A296676() {
    super(0, "1/(1+((log((1-x))-log((1+x)))/2))");
  }
}
