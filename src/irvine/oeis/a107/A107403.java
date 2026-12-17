package irvine.oeis.a107;

import irvine.oeis.gf.EgfSequence;

/**
 * A107403 Expansion of e.g.f. 1/(1 - 3*sinh(x)).
 *
 * E.g.f.: 1/(1-3*sinh(x))
 * @author Georg Fischer
 */
public class A107403 extends EgfSequence {

  /** Construct the sequence. */
  public A107403() {
    super(0, "1/(1-(3*sinh(x)))");
  }
}
