package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012577 cos(arcsinh(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-210/6!*x^6+1260/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012577 extends EgfSequence {

  /** Construct the sequence. */
  public A012577() {
    super(0, "cos((asinh(x)*log(1+x)))");
  }
}
