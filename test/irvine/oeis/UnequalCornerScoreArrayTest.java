package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests simultaneous block comparisons of both sizes.
 * @author Gregory Morse
 */
public class UnequalCornerScoreArrayTest extends TestCase {

  private int score(final int state, final int w, final int r, final int c, final int span) {
    int total = 0;
    for (int j = 0; j <= span; ++j) {
      total += (state >>> ((r + j) * w + c + j) & 1)
        - (state >>> ((r + j) * w + c + span - j) & 1);
    }
    return total;
  }

  private boolean allowed(final int state, final int n, final int k, final int span) {
    for (int r = 0; r + span < n; ++r) {
      for (int c = 0; c + span < k; ++c) {
        final int s = score(state, k, r, c, span);
        if (r != 0 && s == score(state, k, r - 1, c, span) || c != 0 && s == score(state, k, r, c - 1, span)) {
          return false;
        }
      }
    }
    return true;
  }

  public void testBruteForce() {
    final UnequalCornerScoreArray seq = new UnequalCornerScoreArray(1, 3, 3);
    for (int n = 2; n <= 4; ++n) {
      for (int k = 2; k <= 4; ++k) {
        int total = 0;
        for (int state = 0; state < 1 << (n * k); ++state) {
          if (allowed(state, n, k, 1) && allowed(state, n, k, 2)) {
            ++total;
          }
        }
        assertEquals(Z.valueOf(total), seq.matrixElement(n, k));
      }
    }
  }
}
