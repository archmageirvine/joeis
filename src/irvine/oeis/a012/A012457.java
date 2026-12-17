package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012457 sin(arctan(x)^2)=2/2!*x^2-16/4!*x^4+248/6!*x^6-3456/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012457 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012457() {
    super(0, 2, 2, "sin((atan(x)^2))");
  }
}
