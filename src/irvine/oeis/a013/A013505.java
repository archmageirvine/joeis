package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013505 arcsin(sec(x)-sech(x))=2/2!*x^2+242/6!*x^6+680642/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013505 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013505() {
    super(0, 2, 4, "asin((sec(x)-sech(x)))");
  }
}
