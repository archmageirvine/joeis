package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009565 Expansion of e.g.f. sinh(exp(x)*x).
 * @author Sean A. Irvine
 */
public class A009565 extends EgfSequence {

  /** Construct the sequence. */
  public A009565() {
    super(0, "sinh(x*exp(x))");
  }
}
