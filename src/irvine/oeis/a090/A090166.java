package irvine.oeis.a090;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A090166 Number of configurations of the 4 X 3 variant of Sam Loyd's sliding block 15-puzzle that require a minimum of n moves to be reached, starting with the empty square in one of the corners.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A090166 extends FiniteSequence {

  private final int mWidth;
  private final int[] mFactorial;
  private final int[][] mDelta;
  private int mRemaining;
  private BitSet[] mSeen;
  private BitSet[] mFrontier;
  private int mDistance = 0;

  /**
   * Construct the distribution by minimum distance on a rectangular board.
   * @param width number of columns
   * @param height number of rows
   */
  protected A090166(final int width, final int height) {
    final int n = width * height;
    mWidth = width;
    mFactorial = new int[n];
    mFactorial[0] = 1;
    mDelta = new int[n][];
    for (int k = 1; k < n; ++k) {
      mFactorial[k] = Math.multiplyExact(mFactorial[k - 1], k);
      mDelta[k] = new int[k * (k + 1)];
      for (int i = 0; i < mDelta[k].length; ++i) {
        final int a = i / k;
        final int b = i % k;
        mDelta[k][i] = (b - a) * (mFactorial[k] - mFactorial[k - 1]) + (a > b ? -mFactorial[k - 1] : mFactorial[k]);
      }
    }
    // A nondegenerate rectangle reaches exactly one permutation parity per hole.
    mRemaining = (width == 1 || height == 1 ? n : Math.multiplyExact(n, mFactorial[n - 1]) / 2) - 1;
    add(Z.ONE);
  }

  /** Construct the sequence. */
  public A090166() {
    this(3, 4);
  }

  // Rank the permutation with the blank omitted. Swapping adjacent entries
  // changes just two Lehmer digits (a,b) to (b+[a<=b],a-[a>b]).
  private int swap(final int rank, final int pos) {
    final int r = mFactorial.length - 2 - pos;
    final int[] delta = mDelta[r];
    return rank + delta[(rank / mFactorial[r - 1]) % delta.length];
  }

  private int visit(final int hole, final int rank) {
    if (mSeen[hole].get(rank)) {
      return 0;
    }
    mSeen[hole].set(rank);
    mFrontier[hole].set(rank);
    return 1;
  }

  private void advance() {
    if (mSeen == null) {
      final int n = mFactorial.length;
      mSeen = new BitSet[n];
      mFrontier = new BitSet[n];
      for (int k = 0; k < n; ++k) {
        mSeen[k] = new BitSet(mFactorial[n - 1]);
        mFrontier[k] = new BitSet(mFactorial[n - 1]);
      }
      mSeen[0].set(0);
      mFrontier[0].set(0);
    }
    // All blanks in the current layer lie on one checkerboard color.
    int count = 0;
    for (int h = 0; h < mFrontier.length; ++h) {
      if (((h / mWidth + h % mWidth) & 1) != (mDistance & 1)) {
        continue;
      }
      final BitSet set = mFrontier[h];
      for (int r = set.nextSetBit(0); r >= 0; r = set.nextSetBit(r + 1)) {
        if (h % mWidth != 0) {
          count += visit(h - 1, r);
        }
        if (h % mWidth + 1 < mWidth) {
          count += visit(h + 1, r);
        }
        // A vertical move rotates a row's worth of consecutive tiles.
        if (h >= mWidth) {
          int rank = r;
          for (int i = h - mWidth; i <= h - 2; ++i) {
            rank = swap(rank, i);
          }
          count += visit(h - mWidth, rank);
        }
        if (h + mWidth < mFrontier.length) {
          int rank = r;
          for (int i = h + mWidth - 2; i >= h; --i) {
            rank = swap(rank, i);
          }
          count += visit(h + mWidth, rank);
        }
      }
      set.clear();
    }
    ++mDistance;
    mRemaining -= count;
    if (mRemaining == 0) {
      mSeen = null;
      mFrontier = null;
    }
    add(Z.valueOf(count));
  }

  @Override
  public Z next() {
    final Z term = super.next();
    if (term != null || mRemaining == 0) {
      return term;
    }
    advance();
    return super.next();
  }

  @Override
  public Z a(final long n) {
    while (mRemaining > 0 && n >= super.size()) {
      advance();
    }
    return super.a(n);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public int size() {
    while (mRemaining > 0) {
      advance();
    }
    return super.size();
  }

  @Override
  public Z[] getInitTerms() {
    size();
    return super.getInitTerms();
  }
}
