package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012178 cos(tan(arctanh(x)))=1-1/2!*x^2-15/4!*x^4-561/6!*x^6-38623/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012178 extends EgfSequence {

  /** Construct the sequence. */
  public A012178() {
    super(0, 2, "cos(tan(atanh(x)))");
  }
}
