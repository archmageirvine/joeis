package irvine.oeis.a014;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A014488 Weight distribution of [ 17,9,7 ] code over GF(4).
 * @author Sean A. Irvine
 */
public class A014488 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A014488() {
    super(4, 18, 8, 2, 1, Mode.PUNCTURE);
  }
}
