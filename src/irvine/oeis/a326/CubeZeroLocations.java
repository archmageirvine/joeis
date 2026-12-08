package irvine.oeis.a326;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Positions of zeros in the greedy thirteen-direction cube.
 * @author Gregory Morse
 */
public class CubeZeroLocations extends Sequence0 {

  /** Coordinate or flattened index to return. */
  protected enum Mode {
    X, Y, Z_COORDINATE, INDEX
  }

  private final Mode mMode;
  private final CubeLineTraversal mPoint = new CubeLineTraversal();
  private final List<Set<Long>> mLines = new ArrayList<>();
  private final Map<Long, Integer> mLookup = new HashMap<>();
  private final long[] mCurrent = new long[CubeLineTraversal.DIRECTIONS.size()];

  /**
   * Construct the sequence.
   * @param mode coordinate or flattened index
   */
  protected CubeZeroLocations(final Mode mode) {
    mMode = mode;
    for (int k = 0; k < mCurrent.length; ++k) {
      mLines.add(new HashSet<>());
    }
  }

  private void findZero() {
    while (true) {
      mPoint.advance();
      boolean acceptable = true;
      for (int k = 0; k < mCurrent.length; ++k) {
        mCurrent[k] = CubeLineTraversal.DIRECTIONS.get(k).line(mPoint);
        if (mLines.get(k).contains(mCurrent[k])) {
          acceptable = false;
          break;
        }
      }
      if (acceptable) {
        for (int k = 0; k < mCurrent.length; ++k) {
          mLines.get(k).add(mCurrent[k]);
        }
        return;
      }
    }
  }

  // For varying z, every nonvertical predecessor direction decreases x
  // or y, giving only finitely many fixed coordinate pairs to check.
  // Each pair contributes at most one earlier zero that could block z.
  Z zAt(final int x, final int y) {
    final long key = CubeLineTraversal.pair(x, y);
    while (!mLookup.containsKey(key)) {
      findZero();
      mLookup.put(CubeLineTraversal.pair(mPoint.x(), mPoint.y()), mPoint.z());
    }
    return Z.valueOf(mLookup.get(key));
  }

  // For varying y, the only other predecessor direction unbounded in y
  // is (0,-1,+1). A blocker (y',z') then forbids y=y'+z'-z, where
  // z'>z. For L such blockers, both y' and z' are distinct in the plane
  // x fixed, so the sum of their forbidden y is at least L^2.
  // Consequently they cannot cover all y through N apart from a fixed
  // finite set: that would give L=N-O(1) but sum at most N(N+1)/2.
  Z yAt(final int x, final int z) {
    final long key = CubeLineTraversal.pair(x, z);
    while (!mLookup.containsKey(key)) {
      findZero();
      mLookup.put(CubeLineTraversal.pair(mPoint.x(), mPoint.z()), mPoint.y());
    }
    return Z.valueOf(mLookup.get(key));
  }

  @Override
  public Z next() {
    findZero();
    switch (mMode) {
      case X:
        return Z.valueOf(mPoint.x());
      case Y:
        return Z.valueOf(mPoint.y());
      case Z_COORDINATE:
        return Z.valueOf(mPoint.z());
      default:
        return mPoint.index();
    }
  }
}
