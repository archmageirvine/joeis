package irvine.oeis.a146;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A146893 Weight distribution of [40,20,8] double circulant code.
 * @author Georg Fischer, Gregory Morse
 */
public class A146893 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A146893() {
    super(2, 40, 8, 4, 4, Mode.FULL);
  }
}
