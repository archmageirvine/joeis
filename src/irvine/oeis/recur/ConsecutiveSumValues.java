package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Lists sums of consecutive terms of an increasing sequence, by multiplicity.
 * @author Gregory Morse
 */
public class ConsecutiveSumValues extends AbstractSequence {

  private static final class Run implements Comparable<Run> {
    private final Z mSum;
    private final int mEnd;

    Run(final Z sum, final int end) {
      mSum = sum;
      mEnd = end;
    }

    @Override
    public int compareTo(final Run other) {
      return mSum.compareTo(other.mSum);
    }
  }

  private final Sequence mSource;
  private final int mLength;
  private final IntPredicate mAccept;
  private final List<Z> mTerms = new ArrayList<>();
  private final PriorityQueue<Run> mRuns = new PriorityQueue<>();
  private Z mUnstarted = Z.ZERO;
  private boolean mEnded = false;
  private int mStart = 0;

  /**
   * Choose the allowed consecutive runs.
   * @param offset sequence offset
   * @param source increasing sequence of nonnegative summands
   * @param length minimum number of consecutive terms
   * @param accept condition on the number of representations
   */
  protected ConsecutiveSumValues(final int offset, final Sequence source, final int length, final IntPredicate accept) {
    super(offset);
    mSource = source;
    mLength = length;
    mAccept = accept;
    for (int k = 0; k < length; ++k) {
      final Z value = term(k);
      if (value == null) {
        mUnstarted = null;
        break;
      }
      mUnstarted = mUnstarted.add(value);
    }
  }

  private Z term(final int k) {
    while (!mEnded && mTerms.size() <= k) {
      final Z value = mSource.next();
      if (value == null) {
        mEnded = true;
      } else {
        mTerms.add(value);
      }
    }
    return k < mTerms.size() ? mTerms.get(k) : null;
  }

  @Override
  public Z next() {
    while (true) {
      // Start a row of the merge only when its least sum can be the next result.
      while (mUnstarted != null && (mRuns.isEmpty() || mUnstarted.compareTo(mRuns.peek().mSum) <= 0)) {
        mRuns.add(new Run(mUnstarted, mStart + mLength - 1));
        final Z next = term(mStart + mLength);
        mUnstarted = next == null ? null : mUnstarted.subtract(mTerms.get(mStart)).add(next);
        ++mStart;
      }
      if (mRuns.isEmpty()) {
        return null;
      }
      final Z value = mRuns.peek().mSum;
      int count = 0;
      do {
        final Run run = mRuns.poll();
        final Z next = term(run.mEnd + 1);
        if (next != null) {
          mRuns.add(new Run(value.add(next), run.mEnd + 1));
        }
        ++count;
      } while (!mRuns.isEmpty() && mRuns.peek().mSum.equals(value));
      if (mAccept.test(count)) {
        return value;
      }
    }
  }
}
