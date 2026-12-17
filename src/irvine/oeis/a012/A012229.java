package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012229 cosh(arctan(tanh(x)))=1+1/2!*x^2-15/4!*x^4+561/6!*x^6-40415/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012229 extends EgfSequence {

  /** Construct the sequence. */
  public A012229() {
    super(0, 2, "cosh(atan(tanh(x)))");
  }
}
