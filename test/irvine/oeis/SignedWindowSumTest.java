package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SignedWindowSum.Score;
import junit.framework.TestCase;

/**
 * Test the signed sum automaton by exhaustive sign assignment.
 * @author Gregory Morse
 */
public class SignedWindowSumTest extends TestCase {

  private boolean balanced(final int[] weights, final int k, final int sum) {
    return k == weights.length ? sum == 0 : balanced(weights, k + 1, sum + weights[k]) || balanced(weights, k + 1, sum - weights[k]);
  }

  private long brute(final Score score, final int n) {
    final int len = n + (score.triple() ? 2 : 1);
    final int[] weights = new int[n];
    int count = 0;
    for (int w = 0; w < (int) Math.pow(3, len); ++w) {
      int v = w;
      for (int i = 0; i < n; ++i) {
        weights[i] = score.weight(v / 9 % 3, v / 3 % 3, v % 3);
        v /= 3;
      }
      if (balanced(weights, 0, 0)) {
        ++count;
      }
    }
    return count;
  }

  public void testAll() {
    for (final Score score : Score.values()) {
      final Sequence seq = new SignedWindowSum(2, score);
      for (int n = 1; n <= 6; ++n) {
        assertEquals(score.name(), Z.valueOf(brute(score, n)), seq.next());
      }
    }
  }
}
