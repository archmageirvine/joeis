package irvine.oeis.a239;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A239903 List of Restricted-Growth Strings a_{k-1}a_{k-2}...a_{2}a_{1}, with k=2 and a_1 in {0,1} or k&gt;2, a_{k-1}=1 and 0&lt;=a_j&lt;=1+a_{j+1}, for k-1&gt;j&gt;0.
 * @author Gregory Morse
 */
public class A239903 extends Sequence0 {

  private int[] mWord;

  /**
   * Advance one Catalan word, keeping entries above 9 as single symbols.
   * @return the current word, valid until the next call
   */
  protected int[] nextWord() {
    if (mWord == null) {
      mWord = new int[] {0};
    } else {
      for (int k = mWord.length - 1; k > 0; --k) {
        if (mWord[k] <= mWord[k - 1]) {
          ++mWord[k];
          Arrays.fill(mWord, k + 1, mWord.length, 0);
          return mWord;
        }
      }
      mWord = new int[mWord[0] == 0 ? 1 : mWord.length + 1];
      mWord[0] = 1;
    }
    return mWord;
  }

  @Override
  public Z next() {
    final StringBuilder sb = new StringBuilder();
    for (final int d : nextWord()) {
      sb.append(d);
    }
    return new Z(sb.toString());
  }
}
