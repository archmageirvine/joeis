package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009594 Expansion of e.g.f. sinh(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009594 extends EgfSequence {

  /** Construct the sequence. */
  public A009594() {
    super(0, "sinh(sin(x)*exp(x))");
  }
}
