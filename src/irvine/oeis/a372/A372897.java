package irvine.oeis.a372;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A372897 Number of n-digit numbers whose sum of digits is a prime.
 * @author Gregory Morse
 */
public class A372897 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A372897() {
    super(1, Type.PRIME);
  }
}
