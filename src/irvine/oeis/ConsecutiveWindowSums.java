package irvine.oeis;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.LongFunction;

import irvine.math.z.Z;

/**
 * Sorted sums of consecutive terms from a positive, strictly increasing indexed sequence.
 * @author Gregory Morse
 */
public class ConsecutiveWindowSums extends Sequence1 {

  private static final class Window {
    private final Z mSum;
    private final long mStart;
    private final int mLength;

    private Window(final Z sum, final long start, final int length) {
      mSum = sum;
      mStart = start;
      mLength = length;
    }
  }

  private final LongFunction<Z> mTerm;
  private final long mFirst;
  private final int mMinRepresentations;
  private final PriorityQueue<Window> mQueue = new PriorityQueue<>(Comparator.comparing(s -> s.mSum));
  private Z mCurrent = null;
  private int mRepresentations = 0;

  /**
   * Construct the window sums.
   * @param term strictly increasing positive terms by index
   * @param first starting index of the underlying sequence
   * @param minLength least allowed window length
   * @param minRepresentations least number of windows having a reported sum
   */
  public ConsecutiveWindowSums(final LongFunction<Z> term, final long first, final int minLength, final int minRepresentations) {
    mTerm = term;
    mFirst = first;
    mMinRepresentations = minRepresentations;
    Z initial = Z.ZERO;
    for (int j = 0; j < minLength; ++j) {
      initial = initial.add(term.apply(first + j));
    }
    mQueue.add(new Window(initial, first, minLength));
  }

  private void advance() {
    mCurrent = mQueue.peek().mSum;
    mRepresentations = 0;
    do {
      final Window row = mQueue.remove();
      final Z f = mTerm.apply(row.mStart + row.mLength);
      if (row.mStart == mFirst) {
        // The least sum of this length opens the next length.
        mQueue.add(new Window(row.mSum.add(f), mFirst, row.mLength + 1));
      }
      mQueue.add(new Window(row.mSum.subtract(mTerm.apply(row.mStart)).add(f), row.mStart + 1, row.mLength));
      ++mRepresentations;
    } while (mQueue.peek().mSum.equals(mCurrent));
  }

  /**
   * Count representations of successive targets in nondecreasing order.
   * This consumes the same stream as {@link #next()}.
   * @param target next target
   * @return the number of windows whose sum is the target
   */
  public int multiplicity(final Z target) {
    while (mCurrent == null || mCurrent.compareTo(target) < 0) {
      advance();
    }
    return mCurrent.equals(target) ? mRepresentations : 0;
  }

  @Override
  public Z next() {
    do {
      advance();
    } while (mRepresentations < mMinRepresentations);
    return mCurrent;
  }
}
