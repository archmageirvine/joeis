package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012691 sec(tanh(x)*cos(x))=1+1/2!*x^2-15/4!*x^4+57/6!*x^6+13825/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012691 extends EgfSequence {

  /** Construct the sequence. */
  public A012691() {
    super(0, 2, "sec((tanh(x)*cos(x)))");
  }
}
