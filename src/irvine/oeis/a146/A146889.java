package irvine.oeis.a146;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A146889 Weight distribution of [12,6,4] double circulant code.
 * @author Georg Fischer
 */
public class A146889 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A146889() {
    super(2, 12, 4, 2, 2, Mode.FULL);
  }
}
