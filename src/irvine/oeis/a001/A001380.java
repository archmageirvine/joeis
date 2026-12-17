package irvine.oeis.a001;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A001380 Weight distribution of binary Golay code of length 24.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A001380 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A001380() {
    super(2, 24, 8, 4, 4, Mode.FULL);
  }
}
