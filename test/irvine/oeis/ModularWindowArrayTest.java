package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check modular lower bounds against explicit words and direct suffix transitions.
 * @author Gregory Morse
 */
public class ModularWindowArrayTest extends TestCase {

  private long brute(final int[] word, final int at, final int q, final int width) {
    if (at == word.length) {
      return 1;
    }
    int sum = 0;
    for (int j = width == 0 ? 0 : Math.max(0, at - width); j < at; ++j) {
      sum += word[j];
    }
    long count = 0;
    for (int x = sum % q; x < q; ++x) {
      word[at] = x;
      count += brute(word, at + 1, q, width);
    }
    return count;
  }

  public void testWordCounts() {
    for (int width = 0; width <= 4; ++width) {
      final ModularWindowArray seq = new ModularWindowArray(width);
      for (int q = 2; q <= 6; ++q) {
        for (int len = 1; len <= 8; ++len) {
          final Z count = Z.valueOf(brute(new int[len], 0, q, width));
          assertEquals(count, seq.matrixElement(len, q - 1));
          assertEquals(count, ModularWindowArray.count(len, q, width));
        }
      }
    }
  }

  public void testLongOverflow() {
    final int q = 5;
    final int size = q * q * q;
    final ModularWindowArray seq = new ModularWindowArray(3);
    Z[] ref = new Z[size];
    Arrays.fill(ref, Z.ZERO);
    ref[0] = Z.ONE;
    for (int len = 1; len <= 120; ++len) {
      final Z[] next = new Z[size];
      Arrays.fill(next, Z.ZERO);
      Z total = Z.ZERO;
      for (int word = 0; word < size; ++word) {
        final int threshold = (word / (q * q) + word / q % q + word % q) % q;
        for (int x = threshold; x < q; ++x) {
          final int target = word % (q * q) * q + x;
          next[target] = next[target].add(ref[word]);
          total = total.add(ref[word]);
        }
      }
      assertEquals(total, seq.matrixElement(len, q - 1));
      ref = next;
    }
  }
}
