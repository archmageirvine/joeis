package irvine.oeis.a030;

import irvine.oeis.BinaryBchWeightDistribution;

/**
 * A030639 Weight distribution of [128,43,32] extended binary primitive BCH (or XBCH) code.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A030639 extends BinaryBchWeightDistribution {

  /** Construct the sequence. */
  public A030639() {
    super(128, 43, 4);
  }
}
