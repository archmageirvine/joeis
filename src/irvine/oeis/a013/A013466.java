package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013466 sec(arctan(x)-arctanh(x))=1+160/6!*x^6+691200/10!*x^10+19712000/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013466 extends EgfSequence {

  /** Construct the sequence. */
  public A013466() {
    super(0, 2, "sec((atan(x)-atanh(x)))");
  }
}
