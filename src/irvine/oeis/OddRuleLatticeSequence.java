package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.polynomial.BinaryLaurentSupport;
import irvine.math.z.Z;
import irvine.util.Point;

/**
 * Populations of linear odd-rule automata on hexagonal or triangular tiles.
 * @author Gregory Morse
 */
public class OddRuleLatticeSequence extends Sequence0 {

  private static final Point ORIGIN = new Point(0, 0);
  private static final Set<Point> THREE = Set.of(ORIGIN, new Point(1, 0), new Point(0, 1));
  private final BinaryLaurentSupport mCounter;
  private final boolean mTriangular;
  private final boolean mCenter;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param triangular true for triangular tiles, false for hexagonal tiles
   * @param center whether each cell also includes itself in the parity
   */
  protected OddRuleLatticeSequence(final boolean triangular, final boolean center) {
    mTriangular = triangular;
    mCenter = center;
    final Set<Point> neighbors = new HashSet<>(Set.of(new Point(1, 0), new Point(-1, 0),
      new Point(0, 1), new Point(0, -1), new Point(1, -1), new Point(-1, 1)));
    // On triangular tiles, two neighbor steps give these six terms plus
    // the center (three returns). Including the center cancels that term.
    if (triangular != center) {
      neighbors.add(ORIGIN);
    }
    mCounter = new BinaryLaurentSupport(neighbors);
  }

  @Override
  public Z next() {
    final long n = ++mN;
    if (!mTriangular) {
      return mCounter.count(n);
    }
    final long half = n >>> 1;
    if ((n & 1) == 0) {
      return mCounter.count(half);
    }
    final Z opposite = mCounter.count(half, THREE);
    return mCenter ? opposite.add(mCounter.count(half)) : opposite;
  }
}
