package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A181935 Curling number of binary expansion of n.
 * @author Gregory Morse
 */
public class A181935 extends LambdaSequence {

  /**
   * Return the greatest number of equal consecutive blocks at the end of a word.
   * @param s nonempty binary word
   * @return curling number
   */
  public static int curlingNumber(final String s) {
    int best = 1;
    for (int d = 1; d * (best + 1) <= s.length(); ++d) {
      int count = 1;
      for (int k = s.length() - 2 * d; k >= 0 && s.regionMatches(k, s, k + d, d); k -= d) {
        ++count;
      }
      best = Math.max(best, count);
    }
    return best;
  }

  /** Construct the sequence. */
  public A181935() {
    super(0, n -> Z.valueOf(curlingNumber(Long.toBinaryString(n))));
  }
}
