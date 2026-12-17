package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012984 sech(arctan(x)+sin(x))=1-4/2!*x^2+104/4!*x^4-6694/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012984 extends EgfSequence {

  /** Construct the sequence. */
  public A012984() {
    super(0, 2, "sech((atan(x)+sin(x)))");
  }
}
