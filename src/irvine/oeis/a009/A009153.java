package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009153 Expansion of e.g.f. cosh(sinh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009153 extends EgfSequence {

  /** Construct the sequence. */
  public A009153() {
    super(0, "cosh(sinh(x)*exp(x))");
  }
}
