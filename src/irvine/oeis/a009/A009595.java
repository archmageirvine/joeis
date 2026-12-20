package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009595 Expansion of e.g.f. sinh(sin(x)*x), even powers only.
 * @author Sean A. Irvine
 */
public class A009595 extends EgfSequence {

  /** Construct the sequence. */
  public A009595() {
    super(0, 2, "sinh(sin(x)*x)");
  }
}
