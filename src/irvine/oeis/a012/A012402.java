package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012402 arcsinh(arctan(x)*log(x+1)) = 2/2!*x^2 - 3/3!*x^3 - 10/5!*x^5 + 88/6!*x^6 - ...
 * @author Sean A. Irvine
 */
public class A012402 extends EgfSequence {

  /** Construct the sequence. */
  public A012402() {
    super(2, "asinh((atan(x)*log(1+x)))");
  }
}
