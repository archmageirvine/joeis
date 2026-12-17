package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012455 sech(arctan(x)*tan(x))=1-12/4!*x^4-560/8!*x^8+241920/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012455 extends EgfSequence {

  /** Construct the sequence. */
  public A012455() {
    super(0, 2, "sech((atan(x)*tan(x)))");
  }
}
