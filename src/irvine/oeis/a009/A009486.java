package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009486 sin(sin(x)*sin(x)) = 2/2!*x^2 - 8/4!*x^4 - 88/6!*x^6 + 6592/8!*x^8 - ...
 * @author Sean A. Irvine
 */
public class A009486 extends EgfSequence {

  /** Construct the sequence. */
  public A009486() {
    super(0, 2, "sin(sin(x)*sin(x))");
  }
}
