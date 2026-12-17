package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012470 arcsinh(cos(x)*log(x+1))=x-1/2!*x^2-2/3!*x^3+6/4!*x^4+13/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012470 extends EgfSequence {

  /** Construct the sequence. */
  public A012470() {
    super(0, "asinh((cos(x)*log(1+x)))");
  }
}
