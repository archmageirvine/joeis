package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012408 exp(arctan(x)*exp(x))=1+x+3/2!*x^2+8/3!*x^3+25/4!*x^4+100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012408 extends EgfSequence {

  /** Construct the sequence. */
  public A012408() {
    super(0, "exp((atan(x)*exp(x)))");
  }
}
