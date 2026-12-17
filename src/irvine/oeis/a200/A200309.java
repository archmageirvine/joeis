package irvine.oeis.a200;

import irvine.oeis.gf.EgfSequence;

/**
 * A200309 Expansion of e.g.f. 1/(cos(x) - x).
 *
 * E.g.f.: 1/(cos(x) - x)
 * @author Georg Fischer
 */
public class A200309 extends EgfSequence {

  /** Construct the sequence. */
  public A200309() {
    super(0, "1/(cos(x)-x)");
  }
}
