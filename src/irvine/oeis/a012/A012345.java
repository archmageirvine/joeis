package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012345 Coefficients in the expansion sinh(arcsin(x)*arcsin(x)) = 2*x^2/2!+8*x^4/4!+248*x^6/6!+11328*x^8/8!+...
 * @author Sean A. Irvine
 */
public class A012345 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012345() {
    super(0, 2, 2, "sinh((asin(x)^2))");
  }
}
