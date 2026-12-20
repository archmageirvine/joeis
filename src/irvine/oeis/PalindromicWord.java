package irvine.oeis;

import irvine.math.z.Z;

/**
 * Append a middle letter and the reversal of the current word at each step.
 * @author Gregory Morse
 */
public class PalindromicWord extends Sequence1 implements DirectSequence {

  private final long[] mInitial;
  private final Z[] mMiddle = new Z[Long.SIZE];
  private int mSteps = 0;
  private long mN = 0;

  /**
   * Construct the word.
   * @param initial initial letters
   */
  public PalindromicWord(final long... initial) {
    if (initial.length == 0) {
      throw new IllegalArgumentException();
    }
    mInitial = initial.clone();
  }

  /**
   * By default the successive middle letters are the word itself.
   * @param step one-based step
   * @return the middle letter, or null for an empty middle word
   */
  protected Z middle(final int step) {
    return a(step);
  }

  @Override
  public Z a(final long n) {
    if (n < 1) {
      throw new IllegalArgumentException();
    }
    long length = mInitial.length;
    for (int step = 1; n > length; ++step) {
      if (step > mSteps) {
        mMiddle[step] = middle(step);
        mSteps = step;
      }
      final Z mid = mMiddle[step];
      if (mid != null && n == length + 1) {
        return mid;
      }
      // Reflect the second copy into the preceding word, before doubling length.
      final long pos = n - length - (mid == null ? 0 : 1);
      if (pos <= length) {
        return a(length - pos + 1);
      }
      length = n - pos + length;
    }
    return Z.valueOf(mInitial[(int) n - 1]);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
