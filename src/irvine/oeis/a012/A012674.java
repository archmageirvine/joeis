package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012674 sec(tanh(x)*tan(x)) = 1+12/4!*x^4+14672/8!*x^8+120702912/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012674 extends EgfSequence {

  /** Construct the sequence. */
  public A012674() {
    super(0, 4, "sec((tanh(x)*tan(x)))");
  }
}
