package irvine.oeis.a002;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A002337 Weight distribution of [8,4,4] Hamming code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A002337 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A002337() {
    super(2, 8, 4, 4, 1, Mode.FULL);
  }
}
