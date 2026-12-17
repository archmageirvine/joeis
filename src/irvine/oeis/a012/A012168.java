package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012168 sec(tan(arcsinh(x)))=1+1/2!*x^2+9/4!*x^4+201/6!*x^6+7921/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012168 extends EgfSequence {

  /** Construct the sequence. */
  public A012168() {
    super(0, 2, "sec(tan(asinh(x)))");
  }
}
