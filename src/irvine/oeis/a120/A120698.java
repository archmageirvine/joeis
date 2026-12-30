package irvine.oeis.a120;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120698 Restricted growth functions for set partitions.
 * @author Gregory Morse
 */
public class A120698 extends Sequence1 {

  private int[] mWord = new int[0];
  private int mPos = 0;

  /**
   * Advance to the next word in length-lexicographic order.
   * @param limit alphabet size
   * @return the current word, valid until the next call
   */
  protected int[] nextWord(final int limit) {
    for (int k = mWord.length - 1; k > 0; --k) {
      int max = 1;
      for (int j = 0; j < k; ++j) {
        max = Math.max(max, mWord[j]);
      }
      if (mWord[k] < Math.min(limit, max + 1)) {
        ++mWord[k];
        Arrays.fill(mWord, k + 1, mWord.length, 1);
        return mWord;
      }
    }
    mWord = new int[mWord.length + 1];
    Arrays.fill(mWord, 1);
    return mWord;
  }

  @Override
  public Z next() {
    if (mPos == mWord.length) {
      nextWord(Integer.MAX_VALUE);
      mPos = 0;
    }
    return Z.valueOf(mWord[mPos++]);
  }
}
