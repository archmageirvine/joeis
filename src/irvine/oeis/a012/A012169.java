package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012169 sech(tan(arcsinh(x)))=1-1/2!*x^2+1/4!*x^4-1/6!*x^6+449/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012169 extends EgfSequence {

  /** Construct the sequence. */
  public A012169() {
    super(0, 2, "sech(tan(asinh(x)))");
  }
}
