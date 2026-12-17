package irvine.oeis.a317;

import irvine.oeis.gf.EgfSequence;

/**
 * A317280 Expansion of e.g.f. 1/(1 - log(1 + x))^2.
 *
 * E.g.f.: 1/(1 - log(1 + x))^2
 * @author Georg Fischer
 */
public class A317280 extends EgfSequence {

  /** Construct the sequence. */
  public A317280() {
    super(0, "1/((1-log((1+x)))^2)");
  }
}
