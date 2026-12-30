package irvine.oeis.a000;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a133.A133687;

/**
 * A000512 Number of equivalence classes of n X n matrices over {0,1} with rows and columns summing to 3, where equivalence is defined by row and column permutations.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A000512 extends A133687 {

  private final Map<int[], Z> mCache = new TreeMap<>(Arrays::compare);
  private int mN = 0;

  /** Construct the sequence. */
  public A000512() {
    super(1);
  }

  private static Z cycles(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(k - 1));
  }

  // Burnside on row and column permutations. Process one row cycle
  // at a time, exposing column cycles only on their first incidence.
  // cols[0] counts unused columns; other entries encode twice a cycle
  // length plus the residual degree minus one (degree one or two).
  private Z count(final int rows, final int[] cols) {
    if (rows == 0) {
      return Z.ONE;
    }
    final Z cached = mCache.get(cols);
    if (cached != null) {
      return cached;
    }
    Z sum = Z.ZERO;
    final int[] work = Arrays.copyOf(cols, cols.length + 3);
    for (int a = 1; a <= rows; ++a) {
      // The first exposed column cycle must meet this row cycle.
      if (cols.length > 1) {
        final int b = cols[1] / 2;
        final int g = Functions.GCD.i(a, b);
        if (a > (1 + (cols[1] & 1)) * g || b > 3 * g) {
          continue;
        }
      }
      // If possible distinguish one remaining edge of a fixed column.
      // Otherwise distinguish a row and take the cycle containing it.
      final Z ways = cols.length > 1 ? cycles(rows, a) : cycles(rows, a).multiply(a).divide(rows);
      sum = sum.add(attach(rows - a, a, 3, work, 1, cols.length).multiply(ways));
    }
    final Z result = cols.length > 1 ? sum.divide(1 + (cols[1] & 1)) : sum;
    mCache.put(cols, result);
    return result;
  }

  private Z finish(final int rows, final int[] work, final int end) {
    final int[] key = new int[end];
    key[0] = work[0];
    int size = 1;
    for (int i = 1; i < end; ++i) {
      if (work[i] != 0) {
        key[size++] = work[i];
      }
    }
    Arrays.sort(key, 1, size);
    return count(rows, Arrays.copyOf(key, size));
  }

  // An a by b block has g=gcd(a,b) cell orbits. Each selected
  // orbit uses b/g ones per row and a/g ones per column.
  private Z fresh(final int rows, final int a, final int d, final int[] work, final int end, final int left) {
    if (left == 0) {
      return d == 0 ? finish(rows, work, end) : Z.ZERO;
    }
    Z sum = Z.ZERO;
    final int free = work[0];
    for (int b = 1; b <= free && b <= a * d; ++b) {
      final int g = Functions.GCD.i(a, b);
      for (int t = 1; t <= g && t * a <= 3 * g && t * b <= (d - left + 1) * g; ++t) {
        final int rem = 3 - t * a / g;
        if (rem <= rows) {
          work[0] = free - b;
          work[end] = rem == 0 ? 0 : 2 * b + rem - 1;
          final Z term = fresh(rows, a, d - t * b / g, work, end + 1, left - 1);
          sum = sum.add(term.multiply(cycles(free, b)).multiply(Binomial.binomial(g, t)));
          work[0] = free;
        }
      }
    }
    return sum;
  }

  private Z attach(final int rows, final int a, final int d, final int[] work, final int i, final int end) {
    if (d == 0) {
      return finish(rows, work, end);
    }
    if (i == end) {
      Z sum = Z.ZERO;
      for (int k = 1; k <= d; ++k) {
        // New cycles were selected in order.
        sum = sum.add(fresh(rows, a, d, work, end, k).divide(Functions.FACTORIAL.z(k)));
      }
      return sum;
    }
    final int old = work[i];
    final int b = old / 2;
    final int degree = 1 + (old & 1);
    final int g = Functions.GCD.i(a, b);
    // With one incidence left, at most one of a run of equal cycles can be used.
    int next = i + 1;
    if (d == 1 && degree <= rows) {
      while (next < end && work[next] == old) {
        ++next;
      }
    }
    Z sum = Z.ZERO;
    for (int t = i == 1 ? 1 : 0; t <= g && t * a <= degree * g && t * b <= d * g; ++t) {
      final int rem = degree - t * a / g;
      if (rem <= rows) {
        work[i] = rem == 0 ? 0 : 2 * b + rem - 1;
        final Z term = attach(rows, a, d - t * b / g, work, next, end);
        sum = sum.add(term.multiply(Binomial.binomial(g, t)).multiply(i == 1 ? degree - rem : t == 0 ? 1 : next - i));
      }
    }
    work[i] = old;
    return sum;
  }

  @Override
  public Z next() {
    final Z f = Functions.FACTORIAL.z(++mN);
    return count(mN, new int[] {mN}).divide(f.square());
  }
}
