package irvine.oeis.a084;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A084554 Weight distribution of [104,52,20] binary extended quadratic-residue (or QR) code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A084554 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A084554() {
    super(2, 104, 20, 4, 4, Mode.FULL);
  }
}
