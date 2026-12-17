package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012173 sech(tan(tanh(x)))=1-1/2!*x^2+5/4!*x^4-13/6!*x^6-1751/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012173 extends EgfSequence {

  /** Construct the sequence. */
  public A012173() {
    super(0, 2, "sech(tan(tanh(x)))");
  }
}
