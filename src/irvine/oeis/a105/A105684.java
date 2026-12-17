package irvine.oeis.a105;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A105684 Weight distribution of [11,6,5]_3 ternary Golay perfect code.
 * @author Georg Fischer, Gregory Morse
 */
public class A105684 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A105684() {
    super(3, 12, 6, 3, 1, Mode.PUNCTURE);
  }
}
