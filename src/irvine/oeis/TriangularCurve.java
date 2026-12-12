package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Coordinate and inverse maps for the triangular lattice curve T of A334474.
 * @author Gregory Morse
 */
public final class TriangularCurve {

  private TriangularCurve() {
  }

  private static long size(final long side) {
    return (side & 1) == 0 ? (side / 2) * (side + 1) : side * ((side + 1) / 2);
  }

  /**
   * Return the curve coordinates.
   */
  public static Pair<Long, Long> point(final long index) {
    long side = 1;
    final Z n = Z.valueOf(index);
    while (Z.valueOf(side).multiply(side + 1).divide2().compareTo(n) <= 0) {
      side *= 2;
    }
    return point(side, index);
  }

  private static Pair<Long, Long> point(final long side, final long index) {
    if (side <= 2) {
      return new Pair<>(index == 2 ? 1L : 0L, index == 1 ? 1L : 0L);
    }
    final long u = side / 2;
    final long odd = side & 1;
    final long first = size(u);
    final long second = size(u - 1 + odd);
    final long third = size(u + odd);
    if (index < first) {
      return point(u, index);
    }
    if (index < first + second) {
      final Pair<Long, Long> p = point(u - 1 + odd, index - first);
      return new Pair<>(u - 1 + odd - p.left(), 1 - odd + p.left() + p.right());
    }
    if (index < first + second + third) {
      final Pair<Long, Long> p = point(u + odd, index - first - second);
      return new Pair<>(p.left(), u + p.right());
    }
    final Pair<Long, Long> p = point(u, index - first - second - third);
    return new Pair<>(u + odd + p.left(), u - 1 - p.left() - p.right());
  }

  /**
   * Return the curve index of these coordinates.
   */
  public static long position(final long x, final long y) {
    long side = 1;
    while (side <= x + y) {
      side *= 2;
    }
    return position(side, x, y);
  }

  // The four affine copies partition the lattice triangle. Undo the
  // transformation in the copy containing the desired point.
  private static long position(final long side, final long x, final long y) {
    if (side <= 2) {
      return 2 * x + y;
    }
    final long u = side / 2;
    final long odd = side & 1;
    final long first = size(u);
    final long second = size(u - 1 + odd);
    if (x + y < u) {
      return position(u, x, y);
    }
    if (y >= u) {
      return first + second + position(u + odd, x, y - u);
    }
    if (x >= u + odd) {
      final long localX = x - u - odd;
      return first + second + size(u + odd) + position(u, localX, u - 1 - localX - y);
    }
    final long localX = u - 1 + odd - x;
    return first + position(u - 1 + odd, localX, y - 1 + odd - localX);
  }
}
