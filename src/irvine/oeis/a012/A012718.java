package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012718 cosh(arctanh(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+33/4!*x^4+180/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012718 extends EgfSequence {

  /** Construct the sequence. */
  public A012718() {
    super(0, "cosh((atanh(x)*exp(x)))");
  }
}
