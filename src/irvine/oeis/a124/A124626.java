package irvine.oeis.a124;

import irvine.oeis.DivisorSumFilter;

/**
 * A124626 Abundant evil numbers. (Abundant numbers that have an even number of ones in their binary representation).
 * @author Gregory Morse
 */
public class A124626 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A124626() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && (Long.bitCount(n) & 1) == 0;
  }
}
