package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunction1;
import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Regions and intersections formed by the diagonals of a regular polygon.
 * @author Gregory Morse
 */
public final class RegularPolygonRegions {

  private RegularPolygonRegions() { }

  // Intersection of 0->d with i->j, using absolute distances. Its distances along
  // 0->d are in the ratio sin(i)sin(j) : sin(|d-i|)sin(|j-d|), in units of Pi/n.
  private static final class Crossing {
    private final int mI;
    private final int mJ;
    private final double mA;
    private final double mB;

    private Crossing(final int d, final int i, final int j, final double[] sin) {
      mI = i;
      mJ = j;
      mA = sin[i] * sin[j];
      mB = sin[Math.abs(d - i)] * sin[Math.abs(j - d)];
    }

    private int compare(final Crossing other, final int d, final int bits, final Z[] exact) {
      // The error from evaluating four sines of arguments in [0, Pi]
      // and multiplying is below 1e-13. Resolve close calls exactly.
      final double approx = mA * other.mB - mB * other.mA;
      if (Math.abs(approx) > 1e-12) {
        return approx > 0 ? 1 : -1;
      }
      final Z lhs = exact[mI].multiply(exact[mJ]).multiply(exact[Math.abs(d - other.mI)]).multiply(exact[Math.abs(other.mJ - d)]);
      final Z rhs = exact[other.mI].multiply(exact[other.mJ]).multiply(exact[Math.abs(d - mI)]).multiply(exact[Math.abs(mJ - d)]);
      final Z diff = lhs.subtract(rhs);
      return diff.abs().bitLength() <= 3 * bits + 5 ? 0 : diff.signum();
    }
  }

  // Directed segment up to rotation. At its end turn as far left as
  // possible, then rotate the new chord so that it starts at vertex 0.
  private static final class Edge {
    private final int mD;
    private Crossing mExit;
    private boolean mSeen;

    private Edge(final int d) {
      mD = d;
    }

    private int shift() {
      return mExit == null ? mD : mExit.mI;
    }

    private Edge next(final Edge[][][] after) {
      if (mExit == null) {
        return after[after.length - 1 - mD][0][0];
      }
      return after[mExit.mJ - mExit.mI][mD - mExit.mI][after.length - mExit.mJ];
    }
  }

  private static long[] regions(final int n) {
    // 16 times the cross-product difference is an algebraic integer in
    // Q(exp(Pi*i/n)) of degree <= n, with all conjugates bounded by 32.
    // Its nonzero norm is at least 1, so a nonzero difference has magnitude
    // >= 2^(1-5n). Rounding the sines adds less than 32 units of 2^-bits.
    final int bits = 5 * n + 8;
    final Z[] exact = new Z[n];
    final double[] sin = new double[n];
    sines(n, bits, exact, sin);
    final Edge[][][] after = new Edge[n][][];
    final List<Edge> edges = new ArrayList<>();
    // Omit 0->(n-1), which borders the exterior on the left.
    for (int d = 1; d < n - 1; ++d) {
      after[d] = new Edge[d][n - d];
      final Crossing[] points = new Crossing[(d - 1) * (n - d - 1)];
      int pos = 0;
      for (int i = 1; i < d; ++i) {
        for (int j = d + 1; j < n; ++j) {
          points[pos++] = new Crossing(d, i, j, sin);
        }
      }
      final int chord = d;
      Arrays.sort(points, (a, b) -> a.compare(b, chord, bits, exact));
      Edge current = new Edge(d);
      after[d][0][0] = current;
      edges.add(current);
      for (int k = 0; k < points.length; ) {
        final Edge following = new Edge(d);
        edges.add(following);
        final Crossing first = points[k];
        current.mExit = first;
        do {
          final Crossing c = points[k++];
          after[d][c.mI][c.mJ - d] = following;
          if (c.mI + c.mJ > current.mExit.mI + current.mExit.mJ) {
            current.mExit = c;
          }
        } while (k < points.length && first.compare(points[k], d, bits, exact) == 0);
        current = following;
      }
    }
    final long[] counts = new long[n + 1];
    for (final Edge e : edges) {
      if (!e.mSeen) {
        Edge f = e;
        int length = 0;
        int shift = 0;
        do {
          f.mSeen = true;
          ++length;
          shift = (shift + f.shift()) % n;
          f = f.next(after);
        } while (f != e);
        // The walk closes up to a rotation by shift vertices. Its order
        // gives the repetitions per face; the other rotations give copies.
        final int copies = Functions.GCD.i(n, shift);
        counts[length * (n / copies)] += copies;
      }
    }
    return counts;
  }

  private static final MemoryFunction1<long[]> COUNTS = new MemoryFunction1<>() {
    @Override
    protected long[] compute(final int n) {
      return regions(n);
    }
  };

  /**
   * Count regions of a given size formed by all diagonals of a regular polygon.
   * @param n number of vertices of the polygon
   * @param sides number of sides of the region
   * @return the region count
   */
  public static Z count(final int n, final int sides) {
    return sides > n ? Z.ZERO : Z.valueOf(COUNTS.get(n)[sides]);
  }

  private static void sines(final int n, final int bits, final Z[] exact, final double[] sin) {
    for (int k = 1; k <= n / 2; ++k) {
      exact[k] = CR.PI.multiply(k).divide(n).sin().getApprox(-bits);
      exact[n - k] = exact[k];
      sin[k] = Math.sin(Math.PI * k / n);
      sin[n - k] = sin[k];
    }
  }

  /**
   * Count distinct intersections of extended diagonals outside the polygon.
   * @param n number of vertices
   * @return the exterior count
   */
  public static Z exterior(final int n) {
    final int bits = 5 * n + 8;
    final Z[] exact = new Z[n];
    final double[] sin = new double[n];
    sines(n, bits, exact, sin);
    final long[] incidence = new long[n + 1];
    // Choose one diagonal up to rotations and reversal. The endpoints
    // of the other must lie strictly on the same side of this diagonal.
    for (int d = 2; 2 * d <= n; ++d) {
      final List<Crossing> points = new ArrayList<>();
      for (int i = 1; i < n; ++i) {
        for (int j = i + 2; j < n; ++j) {
          if ((j < d || i > d) && (i + j) % n != d) {
            points.add(new Crossing(d, i, j, sin));
          }
        }
      }
      final int chord = d;
      points.sort((a, b) -> a.compare(b, chord, bits, exact));
      for (int k = 0; k < points.size(); ) {
        final int start = k++;
        while (k < points.size() && points.get(start).compare(points.get(k), d, bits, exact) == 0) {
          ++k;
        }
        // Each point occurs on the chosen diagonal and k-start others.
        incidence[k - start + 1] += 2 * d == n ? n / 2 : n;
      }
    }
    Z total = Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      total = total.add(incidence[k] / k);
    }
    return total;
  }
}
