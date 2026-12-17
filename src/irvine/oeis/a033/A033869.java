package irvine.oeis.a033;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A033869 Weight distribution of [79,40,15] binary quadratic-residue (or QR) code.
 * @author Sean A. Irvine
 */
public class A033869 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A033869() {
    super(2, 80, 16, 4, 1, Mode.PUNCTURE);
  }
}
