package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013370 sin(sin(x)-sinh(x))=-2/3!*x^3-2/7!*x^7+2240/9!*x^9-2/11!*x^11...
 * @author Sean A. Irvine
 */
public class A013370 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013370() {
    super(0, 3, 2, "sin((sin(x)-sinh(x)))");
  }
}
