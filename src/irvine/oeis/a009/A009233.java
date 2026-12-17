package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009233 Expansion of e.g.f. exp(sinh(x)*x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009233 extends EgfSequence {

  /** Construct the sequence. */
  public A009233() {
    super(0, 2, "exp(x*sinh(x))");
  }
}
