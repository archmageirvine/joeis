package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012325 cosh(arcsin(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+29/4!*x^4+140/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012325 extends EgfSequence {

  /** Construct the sequence. */
  public A012325() {
    super(0, "cosh((asin(x)*exp(x)))");
  }
}
