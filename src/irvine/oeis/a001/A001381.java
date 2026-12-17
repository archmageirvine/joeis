package irvine.oeis.a001;

import irvine.oeis.SelfDualWeightDistribution;

/**
 * A001381 Weight distribution of binary [ 48,24,12 ] quadratic residue code.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A001381 extends SelfDualWeightDistribution {

  /** Construct the sequence. */
  public A001381() {
    super(2, 48, 12, 4, 4, Mode.FULL);
  }
}
