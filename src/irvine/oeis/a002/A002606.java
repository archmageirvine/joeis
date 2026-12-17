package irvine.oeis.a002;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A002606 Weight distribution of Karlin's [28,14,8] double circulant code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A002606 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A002606() {
    super(2, 28, 8, 2, 2, Mode.FULL);
  }
}
