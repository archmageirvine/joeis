package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013514 sec(sec(x)-sech(x)) = 1+12/4!*x^4+15232/8!*x^8+128432832/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013514 extends EgfSequence {

  /** Construct the sequence. */
  public A013514() {
    super(0, 4, "sec((sec(x)-sech(x)))");
  }
}
