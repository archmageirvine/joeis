package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012896 cosh(sin(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+27/4!*x^4-150/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012896 extends EgfSequence {

  /** Construct the sequence. */
  public A012896() {
    super(0, "cosh((sin(x)+log(1+x)))");
  }
}
