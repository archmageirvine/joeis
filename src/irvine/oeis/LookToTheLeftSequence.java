package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Start with 1 through a given seed size. At each stage append as many
 * copies of the word with its final letter removed as that letter specifies.
 * @author Gregory Morse
 */
public class LookToTheLeftSequence extends Sequence1 implements DirectSequence {

  private final List<Z> mLengths = new ArrayList<>();
  private Z mSum;
  private Z mIndex = Z.ZERO;

  /**
   * Construct the sequence.
   * @param seedSize number of initial letters, at least two
   */
  public LookToTheLeftSequence(final int seedSize) {
    if (seedSize < 2) {
      throw new IllegalArgumentException();
    }
    mLengths.add(Z.valueOf(seedSize));
    mSum = Z.valueOf((long) seedSize * (seedSize + 1L) / 2);
  }

  private int firstStage(final Z position) {
    int lo = 0;
    int hi = mLengths.size() - 1;
    while (lo < hi) {
      final int mid = (lo + hi) >>> 1;
      if (mLengths.get(mid).compareTo(position) < 0) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    return lo;
  }

  private Z letter(final Z position) {
    Z n = position;
    while (n.compareTo(mLengths.get(0)) > 0) {
      final Z prev = mLengths.get(firstStage(n) - 1);
      n = n.subtract(prev).subtract(1).mod(prev.subtract(1)).add(1);
    }
    return n;
  }

  private void advance() {
    final int stage = mLengths.size() - 1;
    final Z length = mLengths.get(stage);
    // At distance d from the last letter, if d < the copied block length,
    // the same letter occurs at distance d+1 in the previous word. Jump over
    // all such steps by finding the first length(j) + j > stage.
    int lo = 0;
    int hi = stage;
    while (lo < hi) {
      final int mid = (lo + hi) >>> 1;
      if (mLengths.get(mid).compareTo(Z.valueOf(stage - mid)) > 0) {
        hi = mid;
      } else {
        lo = mid + 1;
      }
    }
    final Z copies = letter(mLengths.get(lo).subtract(stage - lo));
    mLengths.add(length.add(length.subtract(1).multiply(copies)));
    mSum = mSum.add(mSum.subtract(copies).multiply(copies));
  }

  @Override
  public Z a(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    while (mLengths.get(mLengths.size() - 1).compareTo(n) < 0) {
      advance();
    }
    return letter(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mIndex = mIndex.add(1);
    return a(mIndex);
  }

  /** Count the length or sum of the entire word at each stage. */
  public static class Stages extends Sequence0 {
    private final LookToTheLeftSequence mWord = new LookToTheLeftSequence(2);
    private final boolean mSum;
    private boolean mFirst = true;

    /**
     * Construct the sequence.
     * @param sum true for the sum of letters, false for the length
     */
    protected Stages(final boolean sum) {
      mSum = sum;
    }

    @Override
    public Z next() {
      if (mFirst) {
        mFirst = false;
      } else {
        mWord.advance();
      }
      return mSum ? mWord.mSum : mWord.mLengths.get(mWord.mLengths.size() - 1);
    }
  }
}
