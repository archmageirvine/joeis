package irvine.oeis.a002;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A002393 Weight distribution of [8,4,4] Hamming code omitting 0 terms.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A002393 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A002393() {
    super(2, 8, 4, 4, 4, Mode.FULL);
  }
}
