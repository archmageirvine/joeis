package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012184 sech(tan(arctanh(x)))=1-1/2!*x^2-11/4!*x^4-301/6!*x^6-14839/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012184 extends EgfSequence {

  /** Construct the sequence. */
  public A012184() {
    super(0, 2, "sech(tan(atanh(x)))");
  }
}
