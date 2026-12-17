package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012121 sec(arcsin(arcsinh(x)))=1+1/2!*x^2+5/4!*x^4+109/6!*x^6+3177/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012121 extends EgfSequence {

  /** Construct the sequence. */
  public A012121() {
    super(0, 2, "sec(asin(asinh(x)))");
  }
}
