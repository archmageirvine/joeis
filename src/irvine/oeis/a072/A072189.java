package irvine.oeis.a072;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A072189 Weight distribution of [103,52,19] binary quadratic-residue (or QR) code.
 * @author Sean A. Irvine
 */
public class A072189 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A072189() {
    super(2, 104, 20, 4, 1, Mode.PUNCTURE);
  }
}
