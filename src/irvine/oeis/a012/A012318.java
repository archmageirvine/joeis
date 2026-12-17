package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012318 tan(arcsin(x)*exp(x))=x+2/2!*x^2+6/3!*x^3+32/4!*x^4+240/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012318 extends EgfSequence {

  /** Construct the sequence. */
  public A012318() {
    super(0, "tan((asin(x)*exp(x)))");
  }
}
