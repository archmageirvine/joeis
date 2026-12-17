package irvine.oeis.a054;

import irvine.oeis.gf.EgfSequence;

/**
 * A054479 Number of sets of cycle graphs of 2n nodes where the 2-colored edges alternate colors.
 * @author Sean A. Irvine
 */
public class A054479 extends EgfSequence {

  /** Construct the sequence. */
  public A054479() {
    super(0, 2, "1/sqrt(exp(x^2)*(1-x^2))");
  }
}
