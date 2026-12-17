package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012686 sec(tanh(x)*arctan(x))=1+12/4!*x^4-480/6!*x^6+35280/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012686 extends EgfSequence {

  /** Construct the sequence. */
  public A012686() {
    super(0, 2, "sec((tanh(x)*atan(x)))");
  }
}
