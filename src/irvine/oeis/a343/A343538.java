package irvine.oeis.a343;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A343538 Longest sequence of distinct two-digit numbers (10-99) such that any two or three consecutive terms can be concatenated into a prime number, even when connected into a loop. Smallest number is listed first.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343538 extends FiniteSequence {

  private final Fast mPrime = new Fast();
  private final boolean[] mUsed = new boolean[100];
  private final int[] mPath = new int[90];
  private int[] mBest = {};

  private void search(final int n) {
    final int last = mPath[n - 1];
    final int pair = n == 1 ? 0 : 100 * mPath[n - 2] + last;
    final int end = 100 * last + mPath[0];
    if (n > Math.max(2, mBest.length) && mPrime.isPrime(end) && mPrime.isPrime(100 * pair + mPath[0]) && mPrime.isPrime(100 * end + mPath[1])) {
      mBest = Arrays.copyOf(mPath, n);
    }
    for (int k = mPath[0] + 2; k < 100; k += 2) {
      if (!mUsed[k] && mPrime.isPrime(100 * last + k) && (n == 1 || mPrime.isPrime(100 * pair + k))) {
        mUsed[k] = true;
        mPath[n] = k;
        search(n + 1);
        mUsed[k] = false;
      }
    }
  }

  /** Construct the sequence. */
  public A343538() {
    super(1, FINITE, new int[0]);
    // Each number ends a prime concatenation, so only odd numbers are needed.
    for (int start = 11; start < 100; start += 2) {
      mPath[0] = start;
      search(1);
    }
    for (final int n : mBest) {
      add(Z.valueOf(n));
    }
  }
}
