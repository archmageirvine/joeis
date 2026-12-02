package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001477;

/**
 * Greedy permutation of the nonnegative integers or primes, requiring a shared adjacent digit.
 * @author Gregory Morse
 */
public class CommonDigitGreedyPermutation extends AbstractSequence {
  private final Sequence[] mSources = new Sequence[10];
  private final Z[] mHeads = new Z[10];
  private final Set<Z> mUsed = new HashSet<>();
  private final Z mFirst;
  private Z mPrevious;

  /**
   * Construct the permutation.
   * @param offset sequence offset
   * @param seed first value, or index of the first prime in the prime case
   * @param primes whether to use the primes rather than all nonnegative integers
   */
  protected CommonDigitGreedyPermutation(final int offset, final int seed, final boolean primes) {
    super(offset);
    for (int k = 0; k < mSources.length; ++k) {
      mSources[k] = primes ? new A000040() : new A001477();
    }
    mFirst = primes ? new A000040().skip(seed - 1).next() : Z.valueOf(seed);
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = mFirst;
    } else {
      Z min = null;
      for (final char c : mPrevious.toString().toCharArray()) {
        final int d = c - '0';
        while (mHeads[d] == null || mUsed.contains(mHeads[d])) {
          do {
            mHeads[d] = mSources[d].next();
          } while (mHeads[d].toString().indexOf(c) < 0);
        }
        if (min == null || min.compareTo(mHeads[d]) > 0) {
          min = mHeads[d];
        }
      }
      mPrevious = min;
    }
    mUsed.add(mPrevious);
    return mPrevious;
  }
}
