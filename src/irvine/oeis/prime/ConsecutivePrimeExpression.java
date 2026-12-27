package irvine.oeis.prime;

import irvine.math.z.Z;

/**
 * Prime values of an expression in consecutive primes, or the starting primes giving those values.
 * @author Gregory Morse
 */
public abstract class ConsecutivePrimeExpression extends ConsecutiveSequence {

  private final boolean mFirst;
  private final int mDivisor;
  private Z mValue;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param first return the first prime rather than the expression
   * @param divisor denominator of the expression
   */
  protected ConsecutivePrimeExpression(final int offset, final boolean first, final int divisor) {
    super(offset, 1, 8);
    mFirst = first;
    mDivisor = divisor;
  }

  /** Return the numerator for the current block of primes. */
  protected abstract Z numerator();

  /** Return the prime at the given zero-based position in the block. */
  protected Z prime(final int k) {
    return mTerms[(mCix + k) & mMask];
  }

  @Override
  protected boolean condition() {
    final Z n = numerator();
    if (n.signum() <= 0 || n.mod(mDivisor) != 0) {
      return false;
    }
    mValue = n.divide(mDivisor);
    return mValue.isProbablePrime();
  }

  @Override
  public Z next() {
    final Z p = super.next();
    return mFirst ? p : mValue;
  }
}
