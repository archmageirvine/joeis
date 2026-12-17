package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012838 sec(sec(x)*tanh(x))=1+1/2!*x^2+9/4!*x^4+297/6!*x^6+14385/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012838 extends EgfSequence {

  /** Construct the sequence. */
  public A012838() {
    super(0, 2, "sec((sec(x)*tanh(x)))");
  }
}
