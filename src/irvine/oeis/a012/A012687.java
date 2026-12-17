package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012687 sech(tanh(x)*arctan(x))=1-12/4!*x^4+480/6!*x^6-18480/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012687 extends EgfSequence {

  /** Construct the sequence. */
  public A012687() {
    super(0, 2, "sech((tanh(x)*atan(x)))");
  }
}
