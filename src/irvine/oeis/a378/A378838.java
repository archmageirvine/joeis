package irvine.oeis.a378;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A378838 a(n) is the number of n-digit nonnegative integers with the mean of the digits equal to the digital root.
 * @author Gregory Morse
 */
public class A378838 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A378838() {
    super(1, Type.MEAN_ROOT);
  }
}
