package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.AdjacentZeroSumSequence.Rule;
import junit.framework.TestCase;

/**
 * Check the adjacency rules by enumerating the complete words.
 * @author Gregory Morse
 */
public class AdjacentZeroSumSequenceTest extends TestCase {

  private void count(final int[] word, final int sum, final long[] totals) {
    if (sum != 0) {
      return;
    }
    final boolean[] okay = {true, true, true, true, true, true, true};
    int step = 0;
    for (int k = 1; k < word.length; ++k) {
      final int x = word[k - 1];
      final int y = word[k];
      final int d = y - x;
      okay[0] &= x != 0 || y != 0;
      okay[1] &= x != y;
      okay[2] &= d <= 1;
      okay[3] &= x * y <= 0;
      okay[4] &= Math.floorMod(x, 3) != Math.floorMod(y, 3);
      okay[5] &= d <= 1 && d != 0 && !(d < 0 && step < 0);
      okay[6] &= Math.abs(d) >= 2 && d * step <= 0;
      step = d;
    }
    for (int i = 0; i < totals.length; ++i) {
      if (okay[i]) {
        ++totals[i];
      }
    }
  }

  private void visit(final int[] word, final int k, final int bound, final int sum, final long[] totals) {
    if (k == word.length) {
      count(word, sum, totals);
    } else {
      for (int v = -bound; v <= bound; ++v) {
        word[k] = v;
        visit(word, k + 1, bound, sum + v, totals);
      }
    }
  }

  public void testAdjacencyRules() {
    for (int alphabetBound = 1; alphabetBound <= 3; ++alphabetBound) {
      final Rule[] rules = Rule.values();
      final Sequence[] sequences = new Sequence[rules.length];
      for (int i = 0; i < sequences.length; ++i) {
        sequences[i] = new AdjacentZeroSumSequence(alphabetBound, rules[i]);
      }
      for (int length = 1; length <= 6; ++length) {
        final long[] totals = new long[rules.length];
        visit(new int[length], 0, alphabetBound, 0, totals);
        for (int i = 0; i < totals.length; ++i) {
          assertEquals(rules[i].toString(), Z.valueOf(totals[i]), sequences[i].next());
        }
      }
    }
  }
}
