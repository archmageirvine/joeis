package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009610 sinh(sinh(x)*tan(x)) = 2/2!*x^2 + 12/4!*x^4 + 262/6!*x^6 + 13272/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A009610 extends EgfSequence {

  /** Construct the sequence. */
  public A009610() {
    super(0, 2, "sinh(sinh(x)*tan(x))");
  }
}
