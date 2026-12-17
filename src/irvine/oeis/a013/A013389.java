package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013389 sin(sin(x)-arctanh(x))=-3/3!*x^3-23/5!*x^5-721/7!*x^7-32759/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013389 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013389() {
    super(0, 3, 2, "sin((atanh(x)-sin(x)))");
  }
}
