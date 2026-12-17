package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296438 Expansion of e.g.f. log(1 + arctan(x))*exp(x).
 *
 * E.g.f.: log(1 + arctan(x))*exp(x)
 * @author Georg Fischer
 */
public class A296438 extends EgfSequence {

  /** Construct the sequence. */
  public A296438() {
    super(0, "log((1+atan(x)))*exp(x)");
  }
}
