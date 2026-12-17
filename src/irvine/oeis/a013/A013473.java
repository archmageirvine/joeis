package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013473 arctan(cos(x)-cosh(x))=238/6!*x^6-715682/10!*x^10+12212600398/14!*x^14...
 * @author Sean A. Irvine
 */
public class A013473 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013473() {
    super(0, 2, 4, "atan((cos(x)-cosh(x)))");
  }
}
