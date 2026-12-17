package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013352 sin(sin(x)-tan(x))=-3/3!*x^3-15/5!*x^5-273/7!*x^7-375/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013352 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013352() {
    super(0, 3, 2, "sin((sin(x)-tan(x)))");
  }
}
