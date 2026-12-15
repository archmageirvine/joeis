package irvine.oeis.a147;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A147633 Weight distribution of [128,15,56] extended binary primitive BCH (or XBCH) code.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A147633 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A147633() {
    super(128, 15, 8);
  }
}
