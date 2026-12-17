package irvine.oeis.a320;

import irvine.oeis.gf.EgfSequence;

/**
 * A320344 Expansion of e.g.f. log(1 + x)/(1 - log(1 + x))^2.
 *
 * E.g.f.: log(1 + x)/(1 - log(1 + x))^2
 * @author Georg Fischer
 */
public class A320344 extends EgfSequence {

  /** Construct the sequence. */
  public A320344() {
    super(0, "log((1+x))/((1-log((1+x)))^2)");
  }
}
