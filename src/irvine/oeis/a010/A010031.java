package irvine.oeis.a010;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A010031 Weight distribution of any one of the five doubly-even binary [32,16,8] codes (quadratic residue, Reed-Muller, etc.).
 * @author Sean A. Irvine
 */
public class A010031 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A010031() {
    super(2, 32, 8, 4, 4, Mode.FULL);
  }
}
