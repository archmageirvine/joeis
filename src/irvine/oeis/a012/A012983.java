package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012983 sec(arctan(x)+sin(x))=1+4/2!*x^2+56/4!*x^4+1894/6!*x^6+117288/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012983 extends EgfSequence {

  /** Construct the sequence. */
  public A012983() {
    super(0, 2, "sec((atan(x)+sin(x)))");
  }
}
