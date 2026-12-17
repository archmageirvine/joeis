package irvine.oeis.a119;

import irvine.oeis.gf.EgfSequence;

/**
 * A119882 Expansion of e.g.f.: (1+x)*sech(x).
 *
 * E.g.f.: (1+x)*sech(x)
 * @author Georg Fischer
 */
public class A119882 extends EgfSequence {

  /** Construct the sequence. */
  public A119882() {
    super(0, "(1+x)*sech(x)");
  }
}
