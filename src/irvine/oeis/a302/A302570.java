package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.DivisorSumFilter;

/**
 * A302570 Unitary barely abundant numbers: unitary abundant numbers k such that usigma(k)/k &lt; usigma(m)/m for all unitary abundant numbers m &lt; k, where usigma(k) is the sum of the unitary divisors of k (A034448).
 * @author Gregory Morse
 */
public class A302570 extends DivisorSumFilter {

  private long mNumerator = 0;
  private long mDenominator = 0;

  /**
   * Construct the record sequence.
   * @param type divisor system
   */
  protected A302570(final Type type) {
    super(type, 1);
  }

  /** Construct the sequence. */
  public A302570() {
    this(Type.UNITARY);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    if (sum > 2 * n && (mDenominator == 0 || Z.valueOf(sum).multiply(mDenominator).compareTo(Z.valueOf(n).multiply(mNumerator)) < 0)) {
      mNumerator = sum;
      mDenominator = n;
      return true;
    }
    return false;
  }
}
