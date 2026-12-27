package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.GreedySpiralWalk;
import irvine.oeis.a305.A305575;
import irvine.oeis.a308.A308081;

/**
 * A307110 Index of matching grid point in the bijection between two infinite quadratic grids with one grid rotated by Pi/4 around the common point (0,0), using an enumeration of the grid points by A305575 and A305576.
 * @author Gregory Morse
 */
public class A307110 extends A305575 {

  private final DirectSequence mRank = DirectSequence.create(new A308081());

  // Nearest integer to n / sqrt(2), using floor(sqrt(2*n^2)).
  private static long nearest(final long n) {
    final long r = n >= -Integer.MAX_VALUE && n <= Integer.MAX_VALUE
      ? (Functions.SQRT.l(2 * n * n) + 1) / 2
      : Z.valueOf(n).square().multiply2().sqrt().add(1).divide2().longValueExact();
    return n < 0 ? -r : r;
  }

  /**
   * Match a lattice point to the grid rotated by Pi/4.
   * @param x first coordinate
   * @param y second coordinate
   * @return the paired coordinates
   */
  public static long[] match(final long x, final long y) {
    // tan(Pi/8) = sqrt(2) - 1 and sin(Pi/4) = 1/sqrt(2).
    final long strip = y + nearest(2 * x) - x;
    final long u = x - nearest(strip);
    return new long[] {u, strip + nearest(2 * u) - u};
  }

  @Override
  protected Z value(final long x, final long y) {
    final long[] p = match(x, y);
    return mRank.a(GreedySpiralWalk.number(Lattices.Z2, Lattices.Z2.toPoint(p)));
  }
}
