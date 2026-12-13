package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a088.A088177;
import irvine.oeis.a088.A088178;
import irvine.oeis.a114.A114183;
import irvine.oeis.a119.A119999;
import irvine.oeis.a130.A130571;
import irvine.oeis.a180.A180076;
import junit.framework.TestCase;

/**
 * Check the new parent generators against direct small calculations.
 * @author Gregory Morse
 */
public class ParentGreedyFamiliesTest extends TestCase {

  public void testAdjacentProducts() {
    final Sequence factors = new A088177();
    final Sequence products = new A088178();
    final Set<Integer> used = new HashSet<>();
    int prev = 1;
    assertEquals(Z.ONE, factors.next());
    for (int n = 0; n < 180; ++n) {
      int candidate = 1;
      while (!used.add(candidate * prev)) {
        ++candidate;
      }
      assertEquals(Z.valueOf(candidate), factors.next());
      assertEquals(Z.valueOf(candidate * prev), products.next());
      prev = candidate;
    }
  }

  public void testGreedyDigits() {
    final Sequence seq = new A130571();
    final Set<Integer> used = new HashSet<>();
    int last = -1;
    for (int n = 0; n < 260; ++n) {
      int k = 0;
      while (used.contains(k) || Integer.toString(k).charAt(0) - '0' == last) {
        ++k;
      }
      assertEquals(Z.valueOf(k), seq.next());
      used.add(k);
      last = k % 10;
    }
  }

  private int partitions(final String allowed, final int rest, final int max) {
    if (rest == 0) {
      return 1;
    }
    int count = 0;
    for (int k = Math.min(rest, max); k > 0; --k) {
      if (allowed.contains(Integer.toString(k))) {
        count += partitions(allowed, rest - k, k);
      }
    }
    return count;
  }

  public void testPartitions() {
    final Sequence seq = new A119999();
    for (int n = 0; n <= 130; ++n) {
      assertEquals(Z.valueOf(partitions(Integer.toString(n), n, n)), seq.next());
    }
  }

  public void testDoublingOrRoot() {
    final Sequence seq = new A114183();
    final Set<Long> used = new HashSet<>();
    long current = 1;
    for (int n = 0; n < 300; ++n) {
      assertEquals(Z.valueOf(current), seq.next());
      used.add(current);
      final long root = (long) Math.sqrt(current);
      current = used.contains(root) ? 2 * current : root;
    }
  }

  public void testBinarySubstrings() {
    final Sequence seq = new A180076();
    final Set<Long> used = new HashSet<>();
    long current = 0;
    for (int n = 0; n < 300; ++n) {
      assertEquals(Z.valueOf(current), seq.next());
      used.add(current);
      final String bits = Long.toBinaryString(current);
      long least = Long.MAX_VALUE;
      for (int i = 0; i < bits.length(); ++i) {
        for (int j = i + 1; j <= bits.length(); ++j) {
          final long value = Long.parseLong(bits.substring(i, j), 2);
          if (!used.contains(value)) {
            least = Math.min(least, value);
          }
        }
      }
      current = least == Long.MAX_VALUE ? 3 * current + 1 : least;
    }
  }
}
