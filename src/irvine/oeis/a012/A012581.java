package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012581 cosh(arcsinh(x)*log(x+1))=1+12/4!*x^4-60/5!*x^5+210/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012581 extends EgfSequence {

  /** Construct the sequence. */
  public A012581() {
    super(0, "cosh((asinh(x)*log(1+x)))");
  }
}
