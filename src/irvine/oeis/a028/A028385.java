package irvine.oeis.a028;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A028385 Weight distribution of [ 47,23,12 ] binary quadratic-residue code.
 * @author Georg Fischer, Gregory Morse
 */
public class A028385 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A028385() {
    super(2, 48, 12, 4, 4, Mode.SHORTEN);
  }
}
