package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012840 exp(sec(x)*arctanh(x))=1+x+1/2!*x^2+6/3!*x^3+21/4!*x^4+120/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012840 extends EgfSequence {

  /** Construct the sequence. */
  public A012840() {
    super(0, "exp((sec(x)*atanh(x)))");
  }
}
