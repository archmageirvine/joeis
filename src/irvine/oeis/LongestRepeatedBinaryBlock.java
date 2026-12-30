package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * Longest repeated block in successive prefixes of a two-letter word.
 * @author Gregory Morse
 */
public class LongestRepeatedBinaryBlock extends Sequence1 {

  private final Sequence mSource;
  private final boolean mPositions;
  private final DynamicIntArray mEven = new DynamicIntArray();
  private final DynamicIntArray mOdd = new DynamicIntArray();
  private final DynamicIntArray mLink = new DynamicIntArray();
  private final DynamicIntArray mLength = new DynamicIntArray();
  private int mStates = 1;
  private int mLast = 1;
  private int mBest = 0;

  /**
   * Construct the sequence.
   * @param source binary word (the symbols must have opposite parity)
   * @param positions return the prefix lengths at which new records occur
   */
  protected LongestRepeatedBinaryBlock(final Sequence source, final boolean positions) {
    mSource = source;
    mPositions = positions;
  }

  private void append(final DynamicIntArray edge) {
    // Online suffix automaton. State 1 is the root, 0 a missing edge.
    final int cur = ++mStates;
    mLength.set(cur, mLength.get(mLast) + 1);
    int p = mLast;
    while (p != 0 && edge.get(p) == 0) {
      edge.set(p, cur);
      p = mLink.get(p);
    }
    if (p == 0) {
      mLink.set(cur, 1);
    } else {
      final int q = edge.get(p);
      if (mLength.get(p) + 1 == mLength.get(q)) {
        mLink.set(cur, q);
      } else {
        // Split the old end-position class at the new suffix length.
        final int clone = ++mStates;
        mLength.set(clone, mLength.get(p) + 1);
        mEven.set(clone, mEven.get(q));
        mOdd.set(clone, mOdd.get(q));
        mLink.set(clone, mLink.get(q));
        while (p != 0 && edge.get(p) == q) {
          edge.set(p, clone);
          p = mLink.get(p);
        }
        mLink.set(cur, clone);
        mLink.set(q, clone);
      }
    }
    mLast = cur;
  }

  @Override
  public Z next() {
    final int previous = mBest;
    do {
      append(mSource.next().isEven() ? mEven : mOdd);
      // The suffix link points to the longest suffix seen before.
      mBest = Math.max(mBest, mLength.get(mLink.get(mLast)));
    } while (mPositions && previous == mBest);
    return Z.valueOf(mPositions ? mLength.get(mLast) : mBest);
  }
}
