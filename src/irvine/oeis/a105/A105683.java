package irvine.oeis.a105;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A105683 Weight distribution of [12,6,6]_3 ternary extended Golay code.
 * @author Georg Fischer
 */
public class A105683 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A105683() {
    super(3, 12, 6, 3, 3, Mode.FULL);
  }
}
