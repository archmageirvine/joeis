package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009059 Expansion of e.g.f. cos(sinh(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009059 extends EgfSequence {

  /** Construct the sequence. */
  public A009059() {
    super(0, "cos(sinh(x))/exp(x)");
  }
}
