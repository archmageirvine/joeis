package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012946 sec(tan(x)+sin(x))=1+4/2!*x^2+88/4!*x^4+4918/6!*x^6+512840/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012946 extends EgfSequence {

  /** Construct the sequence. */
  public A012946() {
    super(0, 2, "sec((tan(x)+sin(x)))");
  }
}
