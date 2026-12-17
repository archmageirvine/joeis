package irvine.oeis.a028;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A028383 Weight distribution of [ 31,15,8 ] binary quadratic-residue code.
 * @author Georg Fischer, Gregory Morse
 */
public class A028383 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A028383() {
    super(2, 32, 8, 4, 4, Mode.SHORTEN);
  }
}
