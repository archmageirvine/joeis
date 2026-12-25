package irvine.oeis.triangle;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Dispersion by antidiagonals for rows satisfying a second-order Pell recurrence.
 * @author Gregory Morse
 */
public class PellDispersion extends Triangle {
  /** Least positive integers outside earlier rows of the dispersion. */
  public static final class Seeds extends Sequence1 {
    private final int mTrace;
    private final UnaryOperator<Z> mSecond;
    private final PriorityQueue<Z[]> mPending = new PriorityQueue<>(Comparator.comparing(row -> row[1]));
    private Z mSeed = Z.ZERO;

    /**
     * Construct the seed sequence.
     * @param trace coefficient of the preceding term
     * @param second map from the first to the second row term
     */
    public Seeds(final int trace, final UnaryOperator<Z> second) {
      mTrace = trace;
      mSecond = second;
    }

    @Override
    public Z next() {
      mSeed = mSeed.add(1);
      while (!mPending.isEmpty() && mPending.peek()[1].compareTo(mSeed) <= 0) {
        final Z[] row = mPending.poll();
        if (row[1].equals(mSeed)) {
          mSeed = mSeed.add(1);
        }
        final Z old = row[0];
        row[0] = row[1];
        row[1] = row[1].multiply(mTrace).subtract(old);
        mPending.add(row);
      }
      mPending.add(new Z[] {mSeed, mSecond.apply(mSeed)});
      return mSeed;
    }
  }

  private final int mTrace;
  private final UnaryOperator<Z> mSecond;
  private final Seeds mSeeds;

  /**
   * Construct the dispersion.
   * @param trace coefficient of the preceding term
   * @param second map from a row seed to the second row term
   */
  protected PellDispersion(final int trace, final UnaryOperator<Z> second) {
    super(1);
    mTrace = trace;
    mSecond = second;
    mSeeds = new Seeds(trace, second);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return mSeeds.next();
    }
    final Z previous = get(n - 1, k - 1);
    return k == 1 ? mSecond.apply(previous) : previous.multiply(mTrace).subtract(get(n - 2, k - 2));
  }
}
