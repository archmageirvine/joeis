package irvine.oeis.a151;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A151619 Weight distribution of [256,29,96] extended binary primitive BCH (or XBCH) code.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A151619 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A151619() {
    super(256, 29, 8);
  }
}
