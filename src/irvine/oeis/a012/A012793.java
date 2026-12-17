package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012793 sec(sec(x)*arcsin(x))=1+1/2!*x^2+21/4!*x^4+885/6!*x^6+67753/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012793 extends EgfSequence {

  /** Construct the sequence. */
  public A012793() {
    super(0, 2, "sec((sec(x)*asin(x)))");
  }
}
