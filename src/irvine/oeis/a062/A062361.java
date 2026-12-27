package irvine.oeis.a062;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A062361 Number of triangular regions in regular n-gon with all diagonals drawn.
 * @author Gregory Morse
 */
public class A062361 extends Sequence3 {

  private int mN = 2;

  // Intersection of 0->d with i->j, 0<i<d<j. Its distances along
  // 0->d are in the ratio sin(i)sin(j) : sin(d-i)sin(j-d), in units of Pi/n.
  private static final class Crossing {
    private final int mI;
    private final int mJ;
    private final double mA;
    private final double mB;

    private Crossing(final int d, final int i, final int j, final double[] sin) {
      mI = i;
      mJ = j;
      mA = sin[i] * sin[j];
      mB = sin[d - i] * sin[j - d];
    }

    private int compare(final Crossing other, final int d, final int bits, final Z[] exact) {
      // The error from evaluating four sines of arguments in [0, Pi]
      // and multiplying is below 1e-13. Resolve close calls exactly.
      final double approx = mA * other.mB - mB * other.mA;
      if (Math.abs(approx) > 1e-12) {
        return approx > 0 ? 1 : -1;
      }
      final Z lhs = exact[mI].multiply(exact[mJ]).multiply(exact[d - other.mI]).multiply(exact[other.mJ - d]);
      final Z rhs = exact[other.mI].multiply(exact[other.mJ]).multiply(exact[d - mI]).multiply(exact[mJ - d]);
      final Z diff = lhs.subtract(rhs);
      return diff.abs().bitLength() <= 3 * bits + 5 ? 0 : diff.signum();
    }
  }

  // Directed segment up to rotation. At its end turn as far left as
  // possible, then rotate the new chord so that it starts at vertex 0.
  private static final class Edge {
    private final int mD;
    private Crossing mExit;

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

  @Override
  public Z next() {
    final int n = ++mN;
    // 16 times the cross-product difference is an algebraic integer in
    // Q(exp(Pi*i/n)) of degree <= n, with all conjugates bounded by 32.
    // Its nonzero norm is at least 1, so a nonzero difference has magnitude
    // >= 2^(1-5n). Rounding the sines adds less than 32 units of 2^-bits.
    final int bits = 5 * n + 8;
    final Z[] exact = new Z[n];
    final double[] sin = new double[n];
    for (int k = 1; k <= n / 2; ++k) {
      exact[k] = CR.PI.multiply(k).divide(n).sin().getApprox(-bits);
      exact[n - k] = exact[k];
      sin[k] = Math.sin(Math.PI * k / n);
      sin[n - k] = sin[k];
    }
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
    long count = 0;
    for (final Edge e : edges) {
      final Edge f = e.next(after);
      final Edge g = f.next(after);
      if (g.next(after) == e && (e.shift() + f.shift() + g.shift()) % n == 0) {
        ++count;
      }
    }
    // Restore the rotations and divide by the number of oriented sides.
    return Z.valueOf(count).multiply(n).divide(3);
  }
}
