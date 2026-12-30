package irvine.math.graph;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Burnside counts of regular loopless multigraphs and self-dual bicolored graphs.
 * @author Gregory Morse
 */
public final class RegularCycleCounts {

  private final boolean mDual;
  private final Map<String, Z> mCache = new HashMap<>();

  /**
   * Construct a counter.
   * @param dual count binary matrices fixed up to row and column permutations
   * under transpose, instead of loopless multigraphs
   */
  public RegularCycleCounts(final boolean dual) {
    mDual = dual;
  }

  // In a cycle of length a, edge distances pair d with -d. For the
  // transposed action (i,j) -> (j,p(i)) offsets pair d with 1-d instead.
  // A fixed offset supplies degree one, a paired orbit degree two.
  private Z diagonal(final int a, final int d) {
    if (mDual) {
      return (a & 1) == 0 && (d & 1) != 0 ? Z.ZERO : Binomial.binomial(a / 2, d / 2);
    }
    if ((a & 1) == 0) {
      return Binomial.binomial(a / 2 - 1 + d / 2, d / 2);
    }
    if ((d & 1) != 0 || a == 1) {
      return d == 0 ? Z.ONE : Z.ZERO;
    }
    return Binomial.binomial((a - 3) / 2 + d / 2, d / 2);
  }

  // Each char records the negated cycle length in the high byte and a residual
  // degree in the low byte. Equal cycles are interchangeable.
  private Z fixed(final char[] cycles) {
    Arrays.sort(cycles);
    int first = 0;
    while (first < cycles.length && cycles[first] == 0) {
      ++first;
    }
    if (first == cycles.length) {
      return Z.ONE;
    }
    if (mDual) {
      int available = 0;
      int needed = 0;
      for (int i = first; i < cycles.length; ++i) {
        available += 256 - (cycles[i] >>> 8);
        needed = Math.max(needed, cycles[i] & 255);
      }
      if (needed > available) {
        return Z.ZERO;
      }
    }
    final String key = new String(cycles, first, cycles.length - first);
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    final Z count = between(256 - (cycles[first] >>> 8), cycles[first] & 255, Arrays.copyOfRange(cycles, first + 1, cycles.length), 0);
    mCache.put(key, count);
    return count;
  }

  private Z between(final int a, final int d, final char[] rest, final int start) {
    if (d == 0) {
      return fixed(rest.clone());
    }
    if (start == rest.length) {
      final Z ways = diagonal(a, d);
      return ways.isZero() ? Z.ZERO : ways.multiply(fixed(rest.clone()));
    }
    int end = start + 1;
    while (end < rest.length && rest[end] == rest[start]) {
      ++end;
    }
    final int b = 256 - (rest[start] >>> 8);
    final int g = Functions.GCD.i(a, b);
    // Each of the g orbits contributes b/g and a/g respectively.
    final int max = Math.min(d / (b / g), (rest[start] & 255) / (a / g));
    return distribute(a, d, rest, start, end, g, mDual ? Math.min(g, max) : max);
  }

  // Choose how many of the equal cycles receive multiplicity m.
  private Z distribute(final int a, final int d, final char[] rest, final int start, final int end, final int g, final int m) {
    if (m == 0 || start == end || d == 0) {
      return between(a, d, rest, end);
    }
    Z sum = distribute(a, d, rest, start, end, g, m - 1);
    final char original = rest[start];
    final int step = (256 - (original >>> 8)) / g * m;
    final int take = a / g * m;
    final int limit = Math.min(end - start, d / step);
    final Z choices = Binomial.binomial(mDual ? g : g + m - 1, m);
    Z ways = Z.ONE;
    for (int i = 1; i <= limit; ++i) {
      rest[start + i - 1] = (char) ((original & 255) == take ? 0 : original - take);
      ways = ways.multiply(choices);
      final Z sub = distribute(a, d - step * i, rest, start + i, end, g, m - 1);
      sum = sum.add(sub.multiply(ways).multiply(Binomial.binomial(end - start, i)));
    }
    Arrays.fill(rest, start, start + limit, original);
    return sum;
  }

  /**
   * Average the fixed counts over the cycle types.
   * @param n number of vertices (per color in the bicolored case)
   * @param degree common degree
   * @return number of isomorphism classes
   */
  public Z count(final int n, final int degree) {
    if (mDual && degree > n) {
      return Z.ZERO;
    }
    final int k = mDual ? Math.min(degree, n - degree) : degree;
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    if (n > 255 || k > 255) {
      throw new UnsupportedOperationException();
    }
    final IntegerPartition part = new IntegerPartition(n);
    int[] p;
    Z sum = Z.ZERO;
    while ((p = part.next()) != null) {
      final char[] cycles = new char[p.length];
      for (int i = 0; i < p.length; ++i) {
        cycles[i] = (char) (((256 - p[i]) << 8) | k);
      }
      sum = sum.add(fixed(cycles).multiply(IntegerPartition.permCount(p)));
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }
}
