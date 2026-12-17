package irvine.oeis.a104;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A104336 Weight distribution of [24,12,8] binary Golay code.
 * @author Georg Fischer, Gregory Morse
 */
public class A104336 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A104336() {
    super(2, 24, 8, 4, 1, Mode.FULL);
  }
}
