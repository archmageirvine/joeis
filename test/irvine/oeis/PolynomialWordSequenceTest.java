package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the polynomial-word counts with direct bounded enumeration.
 * @author Gregory Morse
 */
public class PolynomialWordSequenceTest extends TestCase {

  private long brute(final int[] word, final int n, final int order, final int i) {
    if (i < word.length) {
      long count = 0;
      for (int v = 0; v <= n; ++v) {
        word[i] = v;
        count += brute(word, n, order, i + 1);
      }
      return count;
    }
    final int[] differences = word.clone();
    for (int d = 1; d <= order; ++d) {
      for (int j = 0; j < word.length - d; ++j) {
        differences[j] = differences[j + 1] - differences[j];
        if (d == order && differences[j] != 0) {
          return 0;
        }
      }
    }
    return 1;
  }

  public void testBrute() {
    for (int d = 2; d <= 6; ++d) {
      for (int length = d + 1; length <= 9; ++length) {
        final Sequence seq = new PolynomialWordSequence(length, d);
        for (int n = 1; n <= 3; ++n) {
          assertEquals(Z.valueOf(brute(new int[length], n, d, 0)), seq.next());
        }
      }
    }
  }
}
