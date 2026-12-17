package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013316 arcsinh(exp(x)-cos(x))=x+2/2!*x^2-12/4!*x^4-60/5!*x^5+32/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013316 extends EgfSequence {

  /** Construct the sequence. */
  public A013316() {
    super(1, "asinh((exp(x)-cos(x)))");
  }
}
