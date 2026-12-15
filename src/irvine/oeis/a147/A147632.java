package irvine.oeis.a147;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A147632 Weight distribution of [64,16,24] extended binary primitive BCH (or XBCH) code.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A147632 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A147632() {
    super(64, 16, 4);
  }
}
