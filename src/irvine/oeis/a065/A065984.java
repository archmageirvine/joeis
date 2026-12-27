package irvine.oeis.a065;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Pair;

/**
 * A065984 Volume (multiplied by 3) of polyhedron formed by points (i,j,k) in Z^3 with i^2+j^2+k^2 = n.
 * @author Gregory Morse
 */
public class A065984 extends Sequence0 {

  private static final long[] ORIGIN = new long[3];
  private int mN = -1;

  private static long det(final long[] a, final long[] b, final long[] c, final long[] p) {
    final long x = b[0] - p[0];
    final long y = b[1] - p[1];
    final long z = b[2] - p[2];
    final long u = c[0] - p[0];
    final long v = c[1] - p[1];
    final long w = c[2] - p[2];
    return (a[0] - p[0]) * (y * w - z * v) + (a[1] - p[1]) * (z * u - x * w) + (a[2] - p[2]) * (x * v - y * u);
  }

  private static void edge(final Set<Pair<Integer, Integer>> boundary, final int a, final int b) {
    if (!boundary.remove(new Pair<>(b, a))) {
      boundary.add(new Pair<>(a, b));
    }
  }

  static Z volume(final int n) {
    final List<long[]> points = new ArrayList<>();
    final int r = (int) Math.sqrt(n);
    for (long x = -r; x <= r; ++x) {
      final long m = n - x * x;
      for (long y = -(long) Math.sqrt(m); y * y <= m; ++y) {
        final long z = (long) Math.sqrt(m - y * y);
        if (z * z == m - y * y) {
          points.add(new long[] {x, y, z});
          if (z != 0) {
            points.add(new long[] {x, y, -z});
          }
        }
      }
    }
    if (points.size() < 4) {
      return Z.ZERO;
    }
    // Any three points on the sphere form a triangle. Start with both
    // orientations and choose a fourth point outside its plane.
    final List<int[]> faces = new ArrayList<>();
    faces.add(new int[] {0, 1, 2});
    faces.add(new int[] {0, 2, 1});
    int j = 3;
    while (det(points.get(0), points.get(1), points.get(2), points.get(j)) == 0) {
      ++j;
    }
    Collections.swap(points, 3, j);
    for (int k = 3; k < points.size(); ++k) {
      // Remove visible faces, coning their oriented boundary to the new point.
      final Set<Pair<Integer, Integer>> boundary = new HashSet<>();
      final long[] p = points.get(k);
      faces.removeIf(f -> {
        if (det(points.get(f[0]), points.get(f[1]), points.get(f[2]), p) >= 0) {
          return false;
        }
        edge(boundary, f[0], f[1]);
        edge(boundary, f[1], f[2]);
        edge(boundary, f[2], f[0]);
        return true;
      });
      for (final Pair<Integer, Integer> e : boundary) {
        faces.add(new int[] {e.left(), e.right(), k});
      }
    }
    Z sum = Z.ZERO;
    for (final int[] f : faces) {
      sum = sum.add(det(points.get(f[0]), points.get(f[1]), points.get(f[2]), ORIGIN));
    }
    return sum.divide2();
  }

  @Override
  public Z next() {
    return volume(++mN);
  }
}
