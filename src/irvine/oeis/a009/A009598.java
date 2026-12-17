package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009598 Expansion of e.g.f. sinh(sinh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009598 extends EgfSequence {

  /** Construct the sequence. */
  public A009598() {
    super(0, "sinh(sinh(x))*exp(x)");
  }
}
