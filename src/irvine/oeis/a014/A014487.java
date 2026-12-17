package irvine.oeis.a014;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A014487 Weight distribution of [ 18,9,8 ] self-dual code over GF(4).
 * @author Sean A. Irvine
 */
public class A014487 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A014487() {
    super(4, 18, 8, 2, 2, Mode.FULL);
  }
}
