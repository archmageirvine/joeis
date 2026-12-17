package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012887 exp(sin(x)+log(x+1))=1+2*x+3/2!*x^2+3/3!*x^3-3/4!*x^4-23/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012887 extends EgfSequence {

  /** Construct the sequence. */
  public A012887() {
    super(0, "exp((sin(x)+log(1+x)))");
  }
}
