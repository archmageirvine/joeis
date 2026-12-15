package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Append a middle letter and the reversal of the current word at each step.
 * @author Gregory Morse
 */
public class PalindromicWord extends MemorySequence {

  private long mLength;
  private int mStep = 0;

  /**
   * Construct the word.
   * @param initial initial letters
   */
  public PalindromicWord(final long... initial) {
    super(1, initial);
    mLength = initial.length;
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
  protected Z computeNext() {
    if (size() == mLength) {
      final Z mid = middle(++mStep);
      mLength *= 2;
      if (mid != null) {
        ++mLength;
        return mid;
      }
    }
    return a(mLength - size());
  }
}
