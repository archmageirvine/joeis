package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012782 exp(sec(x)*arcsin(x))=1+x+1/2!*x^2+5/3!*x^3+17/4!*x^4+85/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012782 extends EgfSequence {

  /** Construct the sequence. */
  public A012782() {
    super(0, "exp((sec(x)*asin(x)))");
  }
}
