package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013480 sec(cos(x)-cosh(x)) = 1+12/4!*x^4+8512/8!*x^8+41692992/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013480 extends EgfSequence {

  /** Construct the sequence. */
  public A013480() {
    super(0, 4, "sec((cosh(x)-cos(x)))");
  }
}
