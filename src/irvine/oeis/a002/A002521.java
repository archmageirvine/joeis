package irvine.oeis.a002;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A002521 Weight distribution of [ 28,14,9 ] ternary self-dual code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A002521 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A002521() {
    super(3, 28, 9, 3, 3, Mode.FULL);
  }
}
