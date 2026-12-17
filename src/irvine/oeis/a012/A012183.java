package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012183 sec(tan(arctanh(x)))=1+1/2!*x^2+21/4!*x^4+1101/6!*x^6+107209/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012183 extends EgfSequence {

  /** Construct the sequence. */
  public A012183() {
    super(0, 2, "sec(tan(atanh(x)))");
  }
}
