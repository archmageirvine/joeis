package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012447 arctan(arctan(x)*tan(x))=2/2!*x^2-80/6!*x^6-2688/8!*x^8+260608/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012447 extends EgfSequence {

  /** Construct the sequence. */
  public A012447() {
    super(0, 2, "atan((atan(x)*tan(x)))");
  }
}
