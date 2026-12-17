package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013447 sec(tan(x)-arctan(x))=1+160/6!*x^6-1792/8!*x^8+484224/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013447 extends EgfSequence {

  /** Construct the sequence. */
  public A013447() {
    super(0, 2, "sec((tan(x)-atan(x)))");
  }
}
