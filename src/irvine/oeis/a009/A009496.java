package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009496 Expansion of e.g.f. sin(sinh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009496 extends EgfSequence {

  /** Construct the sequence. */
  public A009496() {
    super(0, "sin(sinh(x)*exp(x))");
  }
}
