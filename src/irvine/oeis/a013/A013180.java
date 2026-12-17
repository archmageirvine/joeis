package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013180 sec(arctanh(x)+arctan(x))=1+4/2!*x^2+80/4!*x^4+4480/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013180 extends EgfSequence {

  /** Construct the sequence. */
  public A013180() {
    super(0, 2, "sec((atanh(x)+atan(x)))");
  }
}
