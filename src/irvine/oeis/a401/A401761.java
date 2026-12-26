package irvine.oeis.a401;

import irvine.oeis.gf.GfSequence;

/**
 * A401761 allocated for Hoang Xuan Thanh.
 * @author Sean A. Irvine
 */
public class A401761 extends GfSequence {

  /** Construct the sequence. */
  public A401761() {
    super(1, "x*(1 + x + x^2 + x^3 + 8*x^10 - 8*x^14 + 8*x^20 - 8*x^24 + 8*x^30 - 6*x^34)/((1-x)*(1-x^4))");
  }
}
