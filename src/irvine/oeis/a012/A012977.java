package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012977 cos(arctan(x)+sin(x))=1-4/2!*x^2+40/4!*x^4-934/6!*x^6+42648/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012977 extends EgfSequence {

  /** Construct the sequence. */
  public A012977() {
    super(0, 2, "cos((atan(x)+sin(x)))");
  }
}
