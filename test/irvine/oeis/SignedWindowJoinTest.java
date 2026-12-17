package irvine.oeis;

import irvine.oeis.SignedWindowSum.Score;
import junit.framework.TestCase;

/**
 * Test all boundary joins against the forward automaton.
 * @author Gregory Morse
 */
public class SignedWindowJoinTest extends TestCase {

  public void testJoin() {
    for (final Score score : Score.values()) {
      for (int n = 1; n <= 7; ++n) {
        final Sequence seq = new SignedWindowJoin(n, score);
        for (int k = 1; k <= 3; ++k) {
          final Sequence ref = new SignedWindowSum(k, score);
          ref.skip(n - 1);
          assertEquals(score.name(), ref.next(), seq.next());
        }
      }
    }
  }
}
