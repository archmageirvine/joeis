package irvine.oeis.prime;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Initial primes of consecutive blocks with specified residues.
 * @author Gregory Morse
 */
public class PrimeResiduePattern extends AbstractSequence {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final long[] mWindow;
  private final int mModulus;
  private final int[] mPattern;
  private int mStart = 0;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param modulus modulus
   * @param pattern desired residues in order
   */
  public PrimeResiduePattern(final int offset, final int modulus, final int... pattern) {
    super(offset);
    mModulus = modulus;
    mPattern = pattern.clone();
    mWindow = new long[pattern.length];
    for (int k = 0; k < mWindow.length; ++k) {
      mWindow[k] = mPrimes.nextPrime();
    }
  }

  private boolean matches() {
    for (int k = 0; k < mPattern.length; ++k) {
      if (mWindow[(mStart + k) % mWindow.length] % mModulus != mPattern[k]) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final long p = mWindow[mStart];
      final boolean match = matches();
      mWindow[mStart] = mPrimes.nextPrime();
      mStart = (mStart + 1) % mWindow.length;
      if (match) {
        return Z.valueOf(p);
      }
    }
  }
}
