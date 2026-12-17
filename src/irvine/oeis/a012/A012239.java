package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012239 sech(arctan(arctanh(x)))=1-1/2!*x^2+5/4!*x^4-109/6!*x^6+2729/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012239 extends EgfSequence {

  /** Construct the sequence. */
  public A012239() {
    super(0, 2, "sech(atan(atanh(x)))");
  }
}
