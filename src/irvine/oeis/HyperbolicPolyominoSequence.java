package irvine.oeis;

import irvine.math.graph.HyperbolicCoreCorrection;
import irvine.math.graph.HyperbolicTiling;
import irvine.math.z.Z;
import irvine.oeis.PolygonDissectionSequence.Mode;

/**
 * Polyominoes in the regular hyperbolic tiling with Schlafli symbol {p,q}.
 * Count the small sizes by removing the wound trees and restoring the
 * cyclic configurations, and use exact tile enumeration at larger sizes.
 * @author Gregory Morse
 */
public class HyperbolicPolyominoSequence extends AbstractSequence {
  private final int mP;
  private final int mQ;
  private final boolean mOriented;
  private final int mJunction;
  private final int mBound;
  private final int mCoreBound;
  private HyperbolicTiling mTiling = null;
  private long mN;

  /**
   * Construct the sequence.
   * @param offset first size
   * @param p number of sides per tile
   * @param q number of tiles meeting at a vertex
   * @param oriented true to distinguish mirror images
   */
  protected HyperbolicPolyominoSequence(final int offset, final int p, final int q, final boolean oriented) {
    super(offset);
    if (p < 3 || q < 3 || (p - 2L) * (q - 2L) <= 4) {
      throw new IllegalArgumentException();
    }
    mP = p;
    mQ = q;
    mOriented = oriented;
    mN = offset - 1L;
    mJunction = 2 * q - 2;
    // At most two dual faces fit in this cycle-length range (Euler's
    // inequality, with a separate bound for exactly three faces).
    final int three = 3 * q - (p == 3 ? 6 : 4);
    final int many = 4 * q - (6 * p - 2) / (p - 2);
    final int coarse = 3 * q - 4 * p / (p - 2);
    final int limit = Math.max(coarse, Math.min(three, many)) - 1;
    mBound = Math.min(mJunction + (q >= 6 ? 1 : 0), limit);
    // For p>=4 the star of any interior vertex is convex and has
    // p*(q-2) boundary edges. Below this perimeter all enclosed
    // faces have their vertices on the circuit, so two-face seeds
    // still suffice even when the circuit encloses three or more faces.
    final long faceLimit = p >= 4 ? Math.max(limit, (long) p * (q - 2) - 1) : limit;
    mCoreBound = (int) Math.min(Math.min(mJunction + 4L, faceLimit), Long.SIZE - 1);
  }

  private long cornerJunction() {
    // Two non-adjacent corners of a single tile carry one face each.
    // Sum their marked spanning-tree and one-cycle corrections by Burnside.
    long total = 0;
    for (int sign = 1; sign >= (mOriented ? 1 : -1); sign -= 2) {
      for (int r = 0; r < mP; ++r) {
        for (int a = 0; a < mP; ++a) {
          for (int b = a + 2; b < mP && b - a < mP - 1; ++b) {
            final int x = Math.floorMod(r + sign * a, mP);
            final int y = Math.floorMod(r + sign * b, mP);
            if (x == a && y == b) {
              final long cuts = sign == 1 ? mQ : mQ & 1;
              total += (cuts - 1) * (cuts - 1);
            } else if (x == b && y == a) {
              total += 1 - mQ;
            }
          }
        }
      }
    }
    return total / (mOriented ? mP : 2L * mP);
  }

  private long extraTileCorrection() {
    // Two faces sharing an edge can carry an extra tile on the boundary.
    // The dissections that wind all the way around a face also contribute.
    final long m = mQ - 1L;
    final long boundary = 2 * (m * (mP - 2) - 1);
    final long square = (m - 1) * (m - 1);
    if (mOriented) {
      return boundary * square / 2 + m * m + cornerJunction();
    }
    final long along = 2L * (1 - (mP & 1));
    final long across = 2L * (mQ & 1) * (mP & 1);
    final long grafted = (boundary * square + along * (1 - m) + across * (1 - (m & 1))) / 4;
    final long collisions = (mQ * (m - 1) - (mQ & 1)) / 2;
    return grafted + collisions + cornerJunction();
  }

  private Z markedCount(final long n) {
    final Z trees = PolygonDissectionSequence.count(mP, n, mOriented ? Mode.ORIENTED : Mode.FREE);
    if (n < mQ) {
      return trees;
    }
    final int branches = mP - 2;
    Z lines = Z.ZERO;
    for (int k = mQ; k <= n; ++k) {
      lines = lines.add(PolygonDissectionSequence.power(mP, n - k, k * branches));
      if (!mOriented) {
        lines = lines.add(PolygonDissectionSequence.involution(mP, n - k, k / 2, k & 1, branches));
      }
    }
    Z rings = PolygonDissectionSequence.cyclic(mP, mQ, n - mQ, branches);
    if (!mOriented) {
      lines = lines.divide2();
      rings = rings.add(PolygonDissectionSequence.reflection(mP, mQ, n - mQ, branches)).divide2();
    }
    return trees.subtract(lines).add(rings);
  }

  private long shortCorrection(final long n) {
    // The correction first occurs when two face cycles share one edge.
    // Count their spanning trees and marked one-cycle graphs by the
    // choices of deleted edges on the two outer paths.
    final long m = mQ - 1L;
    final long correction;
    if (n == mJunction) {
      correction = mOriented ? (m - 1) * (m - 2) / 2 : ((m - 2) * (m - 2) - (m & 1)) / 4;
    } else {
      correction = n == mJunction + 1L ? extraTileCorrection() : 0;
    }
    return correction;
  }

  @Override
  public Z next() {
    if (++mN <= mBound) {
      return markedCount(mN).add(shortCorrection(mN));
    }
    if (mTiling == null) {
      mTiling = new HyperbolicTiling(mP, mQ);
    }
    final int n = Math.toIntExact(mN);
    if (n <= mCoreBound) {
      return markedCount(n).add(new HyperbolicCoreCorrection(mTiling, mP, mQ, n, mOriented).correction());
    }
    return mTiling.count(n, mOriented);
  }
}
