package irvine.oeis.a333;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333126 Numbers whose binary representation does not contain a square-subword of length 4 or more.
 * @author Gregory Morse
 */
public class A333126 extends Sequence1 {

  private final ArrayDeque<String> mWords = new ArrayDeque<>();
  private boolean mFirst = true;

  private void append(final String word) {
    final int n = word.length();
    for (int k = 2; 2 * k <= n; ++k) {
      if (word.regionMatches(n - 2 * k, word, n - k, k)) {
        return;
      }
    }
    mWords.add(word);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      mWords.add("1");
      return Z.ZERO;
    }
    final String word = mWords.poll();
    if (word == null) {
      return null;
    }
    append(word + '0');
    append(word + '1');
    return new Z(word, 2);
  }
}
