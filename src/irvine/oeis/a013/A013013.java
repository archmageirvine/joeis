package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013013 exp(sinh(x)+log(x+1))=1+2*x+3/2!*x^2+5/3!*x^3+13/4!*x^4+37/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013013 extends EgfSequence {

  /** Construct the sequence. */
  public A013013() {
    super(0, "exp((sinh(x)+log(1+x)))");
  }
}
