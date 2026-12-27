package irvine.oeis.a073;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073521 The set of 16 consecutive primes with the property that they form a 4 X 4 magic square with the smallest magic constant (258).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073521 extends FiniteSequence {

  private final int mOrder;
  private final boolean mDiagonals;
  private final long[] mPrimes;
  private final long[] mSquare;

  private boolean search(final int pos, final int free, final long target) {
    if (free == 0) {
      if (mDiagonals) {
        long a = 0;
        long b = 0;
        for (int i = 0; i < mOrder; ++i) {
          a += mSquare[i * mOrder + i];
          b += mSquare[(i + 1) * (mOrder - 1)];
        }
        return a == target && b == target;
      }
      return true;
    }
    final boolean endRow = (pos + 1) % mOrder == 0;
    final boolean endCol = pos + mOrder >= mSquare.length;
    long row = target;
    long col = target;
    for (int i = 1; i < mOrder; ++i) {
      if (endRow) {
        row -= mSquare[pos - i];
      }
      if (endCol) {
        col -= mSquare[pos - i * mOrder];
      }
    }
    for (int u = free; u != 0; u &= u - 1) {
      final long p = mPrimes[Integer.numberOfTrailingZeros(u)];
      // Up to symmetry put the smallest corner first, and choose
      // the smaller of its two neighbors in the first row.
      if ((pos == mOrder && p < mSquare[1])
        || ((pos == mOrder - 1 || pos == mSquare.length - mOrder || pos == mSquare.length - 1) && p < mSquare[0])) {
        continue;
      }
      if ((!endRow || row == p) && (!endCol || col == p)) {
        mSquare[pos] = p;
        if (search(pos + 1, free ^ Integer.lowestOneBit(u), target)) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param order order of the square
   * @param diagonals also check the two diagonals
   */
  protected A073521(final int order, final boolean diagonals) {
    super(1, FINITE, new Z[0]);
    mOrder = order;
    mDiagonals = diagonals;
    final int size = order * order;
    mPrimes = new long[size];
    mSquare = new long[size];
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    long sum = 0;
    for (int i = 0; i < size; ++i) {
      mPrimes[i] = primes.nextPrime();
      sum += mPrimes[i];
    }
    // No line of an even number of odd primes can have odd sum.
    while (sum % order != 0 || ((order & 1) == 0 && (sum / order & 1) != 0) || !search(0, (1 << size) - 1, sum / order)) {
      sum -= mPrimes[0];
      System.arraycopy(mPrimes, 1, mPrimes, 0, size - 1);
      mPrimes[size - 1] = primes.nextPrime();
      sum += mPrimes[size - 1];
    }
    for (final long p : mPrimes) {
      add(Z.valueOf(p));
    }
  }

  /** Construct the sequence. */
  public A073521() {
    this(4, true);
  }
}
