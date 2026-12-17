package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013159 arctan(arctanh(x)+log(x+1))=2*x-1/2!*x^2-12/3!*x^3+42/4!*x^4+436/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013159 extends EgfSequence {

  /** Construct the sequence. */
  public A013159() {
    super(0, "atan((atanh(x)+log(1+x)))");
  }
}
