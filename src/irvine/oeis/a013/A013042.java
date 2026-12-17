package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013042 sec(sinh(x)+arcsin(x))=1+4/2!*x^2+96/4!*x^4+5664/6!*x^6+622720/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013042 extends EgfSequence {

  /** Construct the sequence. */
  public A013042() {
    super(0, 2, "sec((sinh(x)+asin(x)))");
  }
}
