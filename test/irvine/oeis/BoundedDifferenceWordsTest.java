package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check bounded-difference counts by literal difference tables.
 * @author Gregory Morse
 */
public class BoundedDifferenceWordsTest extends TestCase {

  private long brute(final int[] word, final int i, final int sum, final int bound, final int order) {
    if (i < word.length) {
      long total = 0;
      for (int d = -bound; d <= bound; ++d) {
        word[i] = d;
        total += brute(word, i + 1, sum + d, bound, order);
      }
      return total;
    }
    if (sum != 0) {
      return 0;
    }
    final int[] differences = word.clone();
    for (int k = 1; k <= order; ++k) {
      for (int j = 0; j < word.length - k; ++j) {
        differences[j] = differences[j + 1] - differences[j];
        if (Math.abs(differences[j]) > bound) {
          return 0;
        }
      }
    }
    return 1;
  }

  public void testTransfer() {
    for (int d = 1; d <= 4; ++d) {
      final BoundedDifferenceWords array = new BoundedDifferenceWords(d);
      for (int k = 1; k <= 3; ++k) {
        for (int n = 1; n <= 6; ++n) {
          assertEquals(Z.valueOf(brute(new int[n], 0, 0, k, d)), array.matrixElement(n, k));
        }
      }
    }
  }
}
