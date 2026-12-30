package irvine.oeis.a006;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006372 Numbers of terms in expressions for coefficients of "Lovelock Lagrangians" (or "Gauss-Bonnet forms") in terms of Riemann-Christoffel curvature tensor and two of its contractions (viz., the Ricci curvature tensor and the Riemann curvature scalar) for n-dimensional differentiable manifolds having a general linear connection.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A006372 extends Sequence0 {

  private final boolean mLoops;
  private final boolean mParallel;
  private int mN;

  /**
   * Construct a sequence of unlabeled digraphs with indegree and outdegree two.
   * @param offset first order
   * @param loops allow loops
   * @param parallel allow parallel arcs
   */
  protected A006372(final int offset, final boolean loops, final boolean parallel) {
    setOffset(offset);
    mN = offset - 1;
    mLoops = loops;
    mParallel = parallel;
  }

  /** Construct the sequence. */
  public A006372() {
    this(0, true, true);
  }

  // Burnside on the adjacency matrix. In a block of a rows and b columns
  // a single orbit uses b/g entries per row and a/g per column, g = gcd(a,b).
  // With both margins two only b = a, 2a or a/2 can occur.
  private Z count(final int[] p, final int i, final char[] free, final Map<String, Z> cache) {
    if (i == p.length) {
      return Z.ONE;
    }
    // Equal cycles are interchangeable, but keep processed rows separate
    // because a future row must still know which column contains its diagonal.
    final char[] c = free.clone();
    for (int j = 0; j < p.length; ) {
      int end = j + 1;
      while (end < p.length && end != i && p[end] == p[j]) {
        ++end;
      }
      Arrays.sort(c, j, end);
      j = end;
    }
    // The total unused capacity (weighted by cycle length) determines i.
    final String key = new String(c);
    final Z known = cache.get(key);
    if (known != null) {
      return known;
    }
    final int a = p[i];
    Z sum = Z.ZERO;
    for (int j = 0; j < p.length; ) {
      final int end = groupEnd(p, c, i, j);
      if (c[j] > 0) {
        final long mult = end - j;
        if (p[j] == 2 * a) {
          --c[j];
          sum = sum.add(count(p, i + 1, c, cache).multiply(mult * a));
          ++c[j];
        } else {
          final int g = choices(p, c, i, j);
          if (g > 0) {
            if (p[j] == a && c[j] == 2) {
              c[j] -= 2;
              sum = sum.add(count(p, i + 1, c, cache).multiply(mult * g * (g + (mParallel ? 1 : -1)) / 2));
              c[j] += 2;
            }
            // Two different target cycles, possibly from the same group.
            for (int k = j; k < p.length; ) {
              final int next = groupEnd(p, c, i, k);
              final long pairs = k == j ? mult * (mult - 1) / 2 : mult * (next - k);
              final int h = choices(p, c, i, k);
              if (pairs > 0 && h > 0) {
                final int t = k == j ? k + 1 : k;
                c[j] -= a / p[j];
                c[t] -= a / p[t];
                sum = sum.add(count(p, i + 1, c, cache).multiply(pairs * g * h));
                c[t] += a / p[t];
                c[j] += a / p[j];
              }
              k = next;
            }
          }
        }
      }
      j = end;
    }
    cache.put(key, sum);
    return sum;
  }

  private int choices(final int[] p, final char[] c, final int i, final int j) {
    if (p[j] == p[i] && c[j] > 0) {
      return p[i] - (i == j && !mLoops ? 1 : 0);
    }
    return 2 * p[j] == p[i] && c[j] == 2 ? p[j] : 0;
  }

  private static int groupEnd(final int[] p, final char[] c, final int i, final int j) {
    int k = j + 1;
    while (j != i && k < p.length && k != i && p[k] == p[j] && c[k] == c[j]) {
      ++k;
    }
    return k;
  }

  private Z f(final int[] p) {
    final char[] c = new char[p.length];
    Arrays.fill(c, (char) 2);
    return count(p, 0, c, new HashMap<>());
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Q sum = Q.ZERO;
    final IntegerPartition part = new IntegerPartition(mN);
    int[] p;
    final int[] c = new int[mN + 1];
    while ((p = part.next()) != null) {
      IntegerPartition.toCountForm(p, c);
      sum = sum.add(new Q(f(p), PartitionUtils.per(c)));
    }
    return sum.toZ();
  }
}
