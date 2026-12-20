package irvine.oeis.a054;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A054873 Number of (S_5 67)-avoiding permutations.
 * @author Sean A. Irvine
 */
public class A054873 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A054873() {
    super(1, "x+2*x^2+6*x^3+24*x^4+480*x^5-2160*x^6-360*x^5*sqrt(1-16*x+36*x^2)");
  }
}
