package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012038 cos(sin(arcsinh(x)))=1-1/2!*x^2+9/4!*x^4-201/6!*x^6+8753/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012038 extends EgfSequence {

  /** Construct the sequence. */
  public A012038() {
    super(0, 2, "cos(sin(asinh(x)))");
  }
}
