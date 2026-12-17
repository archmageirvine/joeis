package irvine.oeis.a190;

import irvine.oeis.gf.EgfSequence;

/**
 * A190123 Expansion of e.g.f.: 1/(1-tan(sin(x))).
 *
 * E.g.f.: 1/(1-tan(sin(x)))
 * @author Georg Fischer
 */
public class A190123 extends EgfSequence {

  /** Construct the sequence. */
  public A190123() {
    super(0, "1/(1-tan(sin(x)))");
  }
}
