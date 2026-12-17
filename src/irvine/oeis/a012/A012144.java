package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012144 sec(arcsin(arctanh(x)))=1+1/2!*x^2+17/4!*x^4+769/6!*x^6+66849/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012144 extends EgfSequence {

  /** Construct the sequence. */
  public A012144() {
    super(0, 2, "sec(asin(atanh(x)))");
  }
}
