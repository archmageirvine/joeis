package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for generalized Fibonacci subset sums.
 * @author Gregory Morse
 */
public class FibonacciSubsetSumSequenceTest extends TestCase {

  private static void check(final int first, final int second) {
    final int limit = 180;
    final List<Integer> parts = new ArrayList<>();
    int a = first;
    int b = second;
    while (a <= limit || b <= limit) {
      parts.add(a);
      final int c = a + b;
      a = b;
      b = c;
    }
    final long[] counts = new long[limit + 1];
    for (int mask = 0; mask < 1 << parts.size(); ++mask) {
      int sum = 0;
      for (int j = 0; j < parts.size(); ++j) {
        if ((mask & (1 << j)) != 0) {
          sum += parts.get(j);
        }
      }
      if (sum <= limit) {
        ++counts[sum];
      }
    }
    final Sequence seq = new FibonacciSubsetSumSequence(first, second);
    for (final long expected : counts) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testDistinctSubsets() {
    check(1, 6);
    check(4, 3);
    check(5, 1);
    check(9, 10);
  }
}
