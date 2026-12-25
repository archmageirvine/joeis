package irvine.oeis.a382;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A382531 Number of n-digit base-10 numbers whose digit sum is equal to ceiling(9*n/2).
 * @author Gregory Morse
 */
public class A382531 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A382531() {
    super(1, Type.CENTRAL);
  }
}
