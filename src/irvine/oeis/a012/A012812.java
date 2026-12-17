package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012812 sec(sec(x)*arctan(x))=1+1/2!*x^2+9/4!*x^4+345/6!*x^6+14833/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012812 extends EgfSequence {

  /** Construct the sequence. */
  public A012812() {
    super(0, 2, "sec((sec(x)*atan(x)))");
  }
}
