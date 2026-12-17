package irvine.oeis.a119;

import irvine.oeis.gf.EgfSequence;

/**
 * A119884 Expansion of e.g.f. sech(x)/(1-x).
 *
 * E.g.f.: sech(x)/(1-x)
 * @author Georg Fischer
 */
public class A119884 extends EgfSequence {

  /** Construct the sequence. */
  public A119884() {
    super(0, "sech(x)/(1-x)");
  }
}
