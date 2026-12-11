package irvine.math.partition;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for counting words under the prefix order on positive multiplicities.
 * @author Gregory Morse
 */
public class PrefixCountWordsTest extends TestCase {

  private long brute(final int remaining, final int[] counts, final int target) {
    if (remaining == 0) {
      for (final int count : counts) {
        if (target == 0 && count == 0 || target > 0 && count != target) {
          return 0;
        }
      }
      return 1;
    }
    long sum = 0;
    for (int k = 0; k < counts.length; ++k) {
      ++counts[k];
      boolean valid = true;
      int previous = Integer.MAX_VALUE;
      for (final int count : counts) {
        if (count != 0) {
          valid &= count <= previous;
          previous = count;
        }
      }
      if (valid) {
        sum += brute(remaining - 1, counts, target);
      }
      --counts[k];
    }
    return sum;
  }

  public void testSupport() {
    for (int k = 0; k <= 4; ++k) {
      for (int n = 0; n <= 6; ++n) {
        assertEquals(Z.valueOf(brute(n, new int[k], -1)), PrefixCountWords.unrestricted(n, k));
        assertEquals(Z.valueOf(brute(n, new int[k], 0)), PrefixCountWords.surjective(n, k));
      }
    }
  }

  public void testBalance() {
    for (int k = 0; k <= 3; ++k) {
      for (int m = 1; m <= 3; ++m) {
        assertEquals(Z.valueOf(brute(k * m, new int[k], m)), PrefixCountWords.balanced(m, k));
      }
      assertEquals(Z.ONE, PrefixCountWords.balanced(0, k));
    }
  }
}
