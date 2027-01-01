package irvine.oeis.a367;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.EditDist;

/**
 * A367797 The successive digits of the number k are the successive "inside Levenshtein distances" of k (except for the last digit of k). See the Comment section for the definition of an "inside Levenshtein distance".
 * @author Gregory Morse
 */
public class A367797 extends Sequence1 {

  private final Queue<Z> mTerms = new ArrayDeque<>();
  private int mLength = 1;

  private void search(final String s) {
    final int i = s.length() + 1;
    if (i == mLength) {
      for (int k = 0; k < 10; ++k) {
        final String t = s + k;
        boolean ok = true;
        for (int j = 1; j < mLength; ++j) {
          if (EditDist.editDistance(t.substring(0, j), t.substring(j)) != t.charAt(j - 1) - '0') {
            ok = false;
            break;
          }
        }
        if (ok) {
          mTerms.add(new Z(t));
        }
      }
    } else {
      // The distance lies between the length difference and the longer length.
      final int min = Math.max(i == 1 ? 1 : 0, Math.abs(mLength - 2 * i));
      final int max = Math.min(9, Math.max(i, mLength - i));
      for (int k = min; k <= max; ++k) {
        search(s + k);
      }
    }
  }

  @Override
  public Z next() {
    // At the first split the distance is at least length - 2.
    while (mTerms.isEmpty() && mLength < 11) {
      ++mLength;
      search("");
    }
    return mTerms.poll();
  }
}
