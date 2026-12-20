package irvine.oeis.a283;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A283627 The number of (n^2) X (n^2) real {0,1}-matrices the square of which is the all-ones matrix.
 * @author Georg Fischer
 */
public class A283627 extends LambdaSequence {

  private static final class Search {
    private final int mN;
    private final int mSize;
    private final long[] mRows;
    private final long[] mReached;

    private Search(final int n) {
      if (n < 1 || n > 8) {
        throw new UnsupportedOperationException("Row exceeds a long mask");
      }
      mN = n;
      mSize = n * n;
      mRows = new long[mSize];
      mReached = new long[mSize];
    }

    private Z search(final int v) {
      if (v == mSize) {
        return Z.ONE;
      }
      // Rows of any two successors of a vertex must be disjoint.
      long allowed = -1L >>> (Long.SIZE - mSize);
      for (int i = 0; i < v; ++i) {
        if ((mRows[i] & (1L << v)) != 0) {
          allowed &= ~mReached[i];
        }
      }
      if (v < mN) {
        // Two looped vertices cannot be adjacent.
        return choose(v, 1L << v, allowed & (-1L << mN), mN - 1, 0);
      }
      return choose(v, 0, allowed & ~(1L << v), mN, 0);
    }

    private Z choose(final int v, final long row, long allowed, final int left, final long reached) {
      if (left == 0) {
        if (v < mN && (row & reached) != 0) {
          return Z.ZERO;
        }
        mRows[v] = row;
        mReached[v] = v < mN ? reached | row : reached;
        for (int i = 0; i < v; ++i) {
          if ((mRows[i] & (1L << v)) != 0) {
            mReached[i] |= row;
          }
        }
        final Z count = search(v + 1);
        for (int i = 0; i < v; ++i) {
          if ((mRows[i] & (1L << v)) != 0) {
            mReached[i] ^= row;
          }
        }
        return count;
      }
      Z sum = Z.ZERO;
      while (Long.bitCount(allowed) >= left) {
        final long bit = Long.lowestOneBit(allowed);
        allowed ^= bit;
        final int w = Long.numberOfTrailingZeros(bit);
        final long extra = w < v ? mRows[w] : 0;
        if ((extra & reached) == 0) {
          sum = sum.add(choose(v, row | bit, allowed, left - 1, reached | extra));
        }
      }
      return sum;
    }

    private Z count() {
      // A commutes with J, so every row and column has sum n. The only
      // nonzero eigenvalue is n (simple), hence there are n loops.
      // Fix the loops and the n-1 other neighbors of the first vertex.
      mRows[0] = 1 | (((1L << (mN - 1)) - 1) << mN);
      mReached[0] = mRows[0];
      return search(1).multiply(Binomial.binomial(mSize, mN)).multiply(Binomial.binomial(mSize - mN, mN - 1));
    }
  }

  /** Construct the sequence. */
  public A283627() {
    super(1, n -> new Search(Math.toIntExact(n)).count());
  }
}
