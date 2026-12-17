package irvine.oeis.a002;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A002289 Weight distribution of [ 23,12,7 ] binary perfect Golay code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A002289 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A002289() {
    super(2, 24, 8, 4, 1, Mode.PUNCTURE);
  }
}
