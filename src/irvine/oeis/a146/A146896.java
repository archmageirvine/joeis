package irvine.oeis.a146;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A146896 Weight distribution of [88,44,16] double circulant code.
 * @author Georg Fischer, Gregory Morse
 */
public class A146896 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A146896() {
    super(2, 88, 16, 4, 4, Mode.FULL);
  }
}
