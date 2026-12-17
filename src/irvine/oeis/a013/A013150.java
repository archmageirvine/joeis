package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013150 sec(tanh(x)+arctan(x))=1+4/2!*x^2+48/4!*x^4+1344/6!*x^6+71680/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013150 extends EgfSequence {

  /** Construct the sequence. */
  public A013150() {
    super(0, 2, "sec((tanh(x)+atan(x)))");
  }
}
