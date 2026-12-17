package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012982 cosh(arctan(x)+sin(x))=1+4/2!*x^2-8/4!*x^4-26/6!*x^6+424/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012982 extends EgfSequence {

  /** Construct the sequence. */
  public A012982() {
    super(0, 2, "cosh((atan(x)+sin(x)))");
  }
}
