package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012531 sec(sinh(x)*sin(x)) = 1+12/4!*x^4+7952/8!*x^8+36180672/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012531 extends EgfSequence {

  /** Construct the sequence. */
  public A012531() {
    super(0, 4, "sec((sinh(x)*sin(x)))");
  }
}
