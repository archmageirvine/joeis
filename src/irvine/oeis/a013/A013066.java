package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013066 sec(sinh(x)+arctan(x)) = 1 + 4/2!*x^2 + 72/4!*x^4 + 3414/6!*x^6 + 293944/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A013066 extends EgfSequence {

  /** Construct the sequence. */
  public A013066() {
    super(0, 2, "sec((sinh(x)+atan(x)))");
  }
}
