package irvine.oeis.a174;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A174533 Almost practical numbers.
 * @author Gregory Morse
 */
public class A174533 extends FilterNumberSequence {

  private static List<long[]> include(final List<long[]> ranges, final long d, final long limit) {
    final List<long[]> next = new ArrayList<>();
    int a = 0;
    int b = 0;
    while (a < ranges.size() || b < ranges.size()) {
      final boolean left = b == ranges.size()
        || a < ranges.size() && ranges.get(a)[0] <= ranges.get(b)[0] + d;
      final long shift = left ? 0 : d;
      final long[] source = ranges.get(left ? a++ : b++);
      final long first = source[0] + shift;
      if (first > limit) {
        break;
      }
      final long last = Math.min(limit, source[1] + shift);
      if (next.isEmpty() || first > next.get(next.size() - 1)[1] + 1) {
        next.add(new long[] {first, last});
      } else {
        final long[] tail = next.get(next.size() - 1);
        tail[1] = Math.max(last, tail[1]);
      }
    }
    return next;
  }

  private static boolean isAlmostPractical(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    long sum = 0;
    for (final Z v : d) {
      sum += v.longValueExact();
    }
    long reach = 0;
    int k = 0;
    while (k < d.length && d[k].compareTo(reach + 1) <= 0) {
      reach += d[k++].longValueExact();
    }
    if (k == d.length) {
      return false;
    }
    final long half = sum / 2;
    final long prefix = Math.min(d[k].longValueExact() - 1, (sum - 1) / 2);
    if (prefix - reach > 1) {
      return false;
    }
    List<long[]> ranges = List.of(new long[] {0, reach});
    for (; k < d.length && d[k].compareTo(half) <= 0; ++k) {
      final long coin = d[k].longValueExact();
      final long end = Math.min(coin - 1, (sum - 1) / 2);
      long missing = end + 1;
      for (final long[] r : ranges) {
        if (r[0] > end) {
          break;
        }
        missing -= Math.min(end, r[1]) - r[0] + 1;
      }
      if (missing > 1) {
        return false;
      }
      ranges = include(ranges, coin, half);
    }
    long covered = 0;
    for (final long[] r : ranges) {
      covered += r[1] - r[0] + 1;
    }
    // Missing sums occur in complementary pairs; the middle cannot be missing.
    return covered == half && ((sum & 1) != 0 || ranges.get(ranges.size() - 1)[1] == half);
  }

  /** Construct the sequence. */
  public A174533() {
    super(1, 1, k -> (k % 3 == 0 || (k & 1) == 0 && (k % 4 == 0 || k % 5 == 0)) && isAlmostPractical(k));
  }
}
