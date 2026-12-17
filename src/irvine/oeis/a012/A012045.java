package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012045 sech(sin(arcsinh(x)))=1-1/2!*x^2+13/4!*x^4-421/6!*x^6+25817/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012045 extends EgfSequence {

  /** Construct the sequence. */
  public A012045() {
    super(0, 2, "sech(sin(asinh(x)))");
  }
}
