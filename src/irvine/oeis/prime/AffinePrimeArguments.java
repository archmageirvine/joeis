package irvine.oeis.prime;

import java.util.Arrays;
import java.util.BitSet;
import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * An ordered input stream for simultaneous affine primality tests.
 * Candidates ruled out by small prime divisors are skipped.
 * @author Gregory Morse
 */
public class AffinePrimeArguments extends Sequence0 {

  private static final int[] PRIMES = {2, 3, 5, 7, 11, 13};
  private static final int PERIOD = 30030;
  private final int[] mResidues;
  private final NavigableSet<Z> mExceptional = new TreeSet<>();
  private Z mBlock;
  private int mPosition;

  /**
   * Construct the candidate stream.
   * @param start smallest input
   * @param forms pairs of positive slopes and integer intercepts
   */
  public AffinePrimeArguments(final int start, final int... forms) {
    if (start < 0 || (forms.length & 1) != 0) {
      throw new IllegalArgumentException();
    }
    final BitSet allowed = new BitSet(PERIOD);
    allowed.set(0, PERIOD);
    for (int k = 0; k < forms.length; k += 2) {
      final int a = forms[k];
      final int b = forms[k + 1];
      if (a <= 0) {
        throw new IllegalArgumentException();
      }
      for (final int p : PRIMES) {
        for (int r = 0; r < p; ++r) {
          if (((long) a * r + b) % p == 0) {
            for (int i = r; i < PERIOD; i += p) {
              allowed.clear(i);
            }
          }
        }
        // A form equal to the sieving prime is not thereby composite.
        final long delta = (long) p - b;
        if (delta % a == 0 && delta / a >= start) {
          mExceptional.add(Z.valueOf(delta / a));
        }
      }
    }
    mResidues = allowed.stream().toArray();
    mBlock = Z.valueOf(start - start % PERIOD);
    final int found = Arrays.binarySearch(mResidues, start % PERIOD);
    mPosition = found >= 0 ? found : -found - 1;
    if (mPosition == mResidues.length) {
      mPosition = 0;
      mBlock = mBlock.add(PERIOD);
    }
  }

  @Override
  public Z next() {
    if (mResidues.length == 0) {
      return mExceptional.pollFirst();
    }
    final Z n = mBlock.add(mResidues[mPosition]);
    if (!mExceptional.isEmpty() && mExceptional.first().compareTo(n) < 0) {
      return mExceptional.pollFirst();
    }
    if (++mPosition == mResidues.length) {
      mPosition = 0;
      mBlock = mBlock.add(PERIOD);
    }
    return n;
  }
}
