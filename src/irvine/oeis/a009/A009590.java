package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009590 Expansion of e.g.f. sinh(sin(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009590 extends EgfSequence {

  /** Construct the sequence. */
  public A009590() {
    super(0, "sinh(sin(x))*exp(x)");
  }
}
