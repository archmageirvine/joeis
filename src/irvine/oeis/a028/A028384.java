package irvine.oeis.a028;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A028384 Weight distribution of [ 47,24,11 ] binary quadratic-residue code.
 * @author Georg Fischer, Gregory Morse
 */
public class A028384 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A028384() {
    super(2, 48, 12, 4, 1, Mode.PUNCTURE);
  }
}
