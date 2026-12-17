package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013297 -arctan(log(x+1)-arctanh(x))=1/2!*x^2+6/4!*x^4+90/6!*x^6+2520/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013297 extends EgfSequence {

  /** Construct the sequence. */
  public A013297() {
    super(0, 2, "atan(atanh(x)-log(1+x))");
  }
}
