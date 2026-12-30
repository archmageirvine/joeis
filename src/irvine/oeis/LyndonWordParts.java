package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Concatenated letters of Lyndon compositions or normal Lyndon words.
 * @author Gregory Morse
 */
public class LyndonWordParts extends Sequence1 {

  private final boolean mNormal;
  private final boolean mReverse;
  private final ArrayDeque<Integer> mLetters = new ArrayDeque<>();
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param normal use normal words by length instead of compositions by sum
   * @param reverse reverse the order of the words within each row
   */
  protected LyndonWordParts(final boolean normal, final boolean reverse) {
    mNormal = normal;
    mReverse = reverse;
  }

  private void generate(final int[] word, final int pos, final int remaining) {
    if (remaining == 0) {
      final int[] parts = Arrays.copyOf(word, pos);
      if ((!mNormal || Arrays.stream(parts).max().getAsInt() == Arrays.stream(parts).distinct().count())
        && CompositionLyndonCounts.length(parts, false) == 1) {
        for (final int value : parts) {
          mLetters.add(value);
        }
      }
      return;
    }
    final int limit = mNormal ? (pos == 0 ? 1 : mN) : remaining;
    for (int k = 1; k <= limit; ++k) {
      word[pos] = mReverse ? limit + 1 - k : k;
      generate(word, pos + 1, remaining - (mNormal ? 1 : word[pos]));
    }
  }

  @Override
  public Z next() {
    if (mLetters.isEmpty()) {
      ++mN;
      generate(new int[mN], 0, mN);
    }
    return Z.valueOf(mLetters.remove());
  }
}
