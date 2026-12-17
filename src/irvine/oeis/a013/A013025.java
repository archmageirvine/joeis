package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013025 Expansion of e.g.f. exp(sinh(x) + sin(x)).
 * @author Sean A. Irvine
 */
public class A013025 extends EgfSequence {

  /** Construct the sequence. */
  public A013025() {
    super(0, "exp((sinh(x)+sin(x)))");
  }
}
