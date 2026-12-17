package irvine.oeis.a317;

import irvine.oeis.gf.EgfSequence;

/**
 * A317411 Expansion of e.g.f. tanh(x/(1 - x)).
 *
 * E.g.f.:
 * @author Georg Fischer
 */
public class A317411 extends EgfSequence {

  /** Construct the sequence. */
  public A317411() {
    super(0, "tanh((x/(1-x)))");
  }
}
