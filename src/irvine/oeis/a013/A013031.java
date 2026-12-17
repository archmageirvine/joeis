package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013031 sec(sinh(x)+sin(x))=1+4/2!*x^2+80/4!*x^4+3928/6!*x^6+359040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013031 extends EgfSequence {

  /** Construct the sequence. */
  public A013031() {
    super(0, 2, "sec((sinh(x)+sin(x)))");
  }
}
