package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012985 exp(arctan(x)+arcsin(x))=1+2*x+4/2!*x^2+7/3!*x^3+8/4!*x^4+25/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012985 extends EgfSequence {

  /** Construct the sequence. */
  public A012985() {
    super(0, "exp((atan(x)+asin(x)))");
  }
}
