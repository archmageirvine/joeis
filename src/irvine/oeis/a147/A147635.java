package irvine.oeis.a147;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A147635 Weight distribution of [128,22,48] extended binary primitive BCH (or XBCH) code.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A147635 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A147635() {
    super(128, 22, 8);
  }
}
