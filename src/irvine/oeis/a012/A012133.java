package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012133 sech(arcsin(tanh(x)))=1-1/2!*x^2+9/4!*x^4-201/6!*x^6+8369/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012133 extends EgfSequence {

  /** Construct the sequence. */
  public A012133() {
    super(0, 2, "sech(asin(tanh(x)))");
  }
}
