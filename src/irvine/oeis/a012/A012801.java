package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012801 exp(sec(x)*arctan(x))=1+x+1/2!*x^2+2/3!*x^3+5/4!*x^4+40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012801 extends EgfSequence {

  /** Construct the sequence. */
  public A012801() {
    super(0, "exp((sec(x)*atan(x)))");
  }
}
