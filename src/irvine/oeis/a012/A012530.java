package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012530 arctanh(sinh(x)*sin(x)) = 2/2!*x^2+232/6!*x^6+685472/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012530 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012530() {
    super(0, 2, 4, "atanh((sinh(x)*sin(x)))");
  }
}
