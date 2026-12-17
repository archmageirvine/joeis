package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012460 cos(arctan(x)^2)=1-12/4!*x^4+480/6!*x^6-27888/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012460 extends EgfSequence {

  /** Construct the sequence. */
  public A012460() {
    super(0, 2, "cos((atan(x)^2))");
  }
}
