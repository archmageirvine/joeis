package irvine.oeis.a151;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A151564 Weight distribution of [256,13,120] extended binary primitive BCH (or XBCH) code.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A151564 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A151564() {
    super(256, 13, 8);
  }
}
