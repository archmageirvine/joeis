package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A262500 Number of binary, minimal instances of Zimin word Z_n that begin with 0.
 * @author Georg Fischer
 */
public class A262500 extends Sequence1 {

  private int mN = 0;

  private boolean instance(final String word, final int start, final int end, final int rank) {
    if (rank == 1) {
      return true;
    }
    // A nonempty middle word separates two identical instances of lower rank.
    for (int k = 1; 2 * k < end - start; ++k) {
      if (word.regionMatches(start, word, end - k, k) && instance(word, start, start + k, rank - 1)) {
        return true;
      }
    }
    return false;
  }

  private Z count(final String word) {
    // All earlier prefixes avoided the pattern. Only suffixes can be new.
    for (int start = word.length() - 1; start >= 0; --start) {
      if (instance(word, start, word.length(), mN)) {
        return start == 0 ? Z.ONE : Z.ZERO;
      }
    }
    return count(word + '0').add(count(word + '1'));
  }

  @Override
  public Z next() {
    ++mN;
    return count("0");
  }
}
