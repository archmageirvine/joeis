package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012145 sech(arcsin(arctanh(x)))=1-1/2!*x^2-7/4!*x^4-169/6!*x^6-9199/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012145 extends EgfSequence {

  /** Construct the sequence. */
  public A012145() {
    super(0, 2, "sech(asin(atanh(x)))");
  }
}
