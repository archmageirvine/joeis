package irvine.oeis.a010;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A010032 Weight distribution of binary (16,256,6) nonlinear Nordstrom-Robinson code.
 * @author Sean A. Irvine
 */
public class A010032 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A010032() {
    super(2, 16, 6, 2, 2, Mode.FULL);
  }
}
