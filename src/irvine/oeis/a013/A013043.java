package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013043 sech(sinh(x)+arcsin(x))=1-4/2!*x^2+64/4!*x^4-2464/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013043 extends EgfSequence {

  /** Construct the sequence. */
  public A013043() {
    super(0, 2, "sech((sinh(x)+asin(x)))");
  }
}
