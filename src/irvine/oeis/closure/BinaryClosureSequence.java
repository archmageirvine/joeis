package irvine.oeis.closure;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Increasing closure of a set of positive integers under a binary operation.
 * @author Gregory Morse
 */
public class BinaryClosureSequence extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private final BinaryOperator<Z> mOp;
  private final boolean mLargerFirst;
  private final boolean mPrime;
  private final PriorityQueue<Cursor> mQueue = new PriorityQueue<>(Comparator.comparing(c -> c.mValue));

  private final class Cursor {
    private final int mRow;
    private final int mStep;
    private int mIndex;
    private final boolean mSwap;
    private Z mValue;

    private Cursor(final int row, final int index, final int step, final boolean swap) {
      mRow = row;
      mIndex = index;
      mStep = step;
      mSwap = swap;
    }

    private Cursor(final Z seed) {
      mRow = -1;
      mStep = 0;
      mSwap = false;
      mValue = seed;
    }

    private void advance() {
      if (mIndex >= 0 && mIndex <= mRow) {
        mValue = value(mRow, mIndex, mSwap);
        mIndex += mStep;
        mQueue.add(this);
      }
    }
  }

  /**
   * Each positive result must exceed both arguments. With the larger argument
   * fixed, the values in the smaller argument must decrease then increase
   * (either part may be empty).
   * @param op operation
   * @param largerFirst whether it suffices to try the larger argument first
   * @param prime retain only prime results of the operation
   * @param seeds starting set
   */
  protected BinaryClosureSequence(final BinaryOperator<Z> op, final boolean largerFirst, final boolean prime, final long... seeds) {
    mOp = op;
    mLargerFirst = largerFirst;
    mPrime = prime;
    for (final long seed : seeds) {
      mQueue.add(new Cursor(Z.valueOf(seed)));
    }
  }

  private Z value(final int row, final int j, final boolean swap) {
    final Z x = mTerms.get(row);
    final Z y = mTerms.get(j);
    return swap ? mOp.apply(y, x) : mOp.apply(x, y);
  }

  private void insert(final int row, final boolean swap) {
    // Split at the minimum and merge both sorted streams lazily.
    int lo = 0;
    int hi = row;
    while (lo < hi) {
      final int mid = (lo + hi) >>> 1;
      if (value(row, mid, swap).compareTo(value(row, mid + 1, swap)) > 0) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    new Cursor(row, lo, 1, swap).advance();
    new Cursor(row, lo - 1, -1, swap).advance();
  }

  @Override
  public Z next() {
    while (!mQueue.isEmpty()) {
      final Z n = mQueue.peek().mValue;
      boolean seed = false;
      do {
        final Cursor c = mQueue.remove();
        seed |= c.mRow < 0;
        c.advance();
      } while (!mQueue.isEmpty() && n.equals(mQueue.peek().mValue));
      if (seed || (n.signum() > 0 && (!mPrime || n.isProbablePrime()))) {
        final int row = mTerms.size();
        mTerms.add(n);
        insert(row, false);
        if (!mLargerFirst) {
          insert(row, true);
        }
        return n;
      }
    }
    return null;
  }
}
