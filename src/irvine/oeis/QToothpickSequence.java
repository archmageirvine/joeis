package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Quarter-circle growth on the square lattice.
 * @author Gregory Morse
 */
public class QToothpickSequence extends Sequence0 {

  /** Seed and boundary condition. */
  protected enum Seed {
    SINGLE, OPPOSITE, CORNER, ADJACENT, SEPARATED
  }

  /** Statistic of the occupied squares. */
  protected enum Mode {
    COUNT, CIRCLES, DIAMONDS, HEARTS
  }

  private static final int[] DX = {1, -1, -1, 1};
  private static final int[] DY = {1, 1, -1, -1};
  private static final int[][] HEART = {
    {0, 0, 0}, {1, 0, 1}, {-1, 1, 2}, {2, 1, 3}, {-1, 2, 1},
    {0, 2, 0}, {1, 2, 1}, {2, 2, 0}, {0, 1, -1}, {1, 1, -1}
  };
  private final Map<Long, Integer> mOccupied = new HashMap<>();
  private final Map<Long, Integer> mDegree = new HashMap<>();
  private final boolean mQuadrant;
  private final Mode mMode;
  private Map<Long, Integer> mFront = new HashMap<>();
  private boolean mStarted = false;

  /**
   * Construct the automaton.
   * @param seed initial arcs and boundary
   * @param mode statistic to report
   */
  protected QToothpickSequence(final Seed seed, final Mode mode) {
    mMode = mode;
    mQuadrant = seed != Seed.SINGLE && seed != Seed.OPPOSITE;
    switch (seed) {
      case CORNER:
        mFront.put(ToothpickLattice.point(0, 0), 1);
        break;
      case ADJACENT:
        mFront.put(ToothpickLattice.point(0, 1), 1);
        mFront.put(ToothpickLattice.point(1, 0), 3);
        break;
      case SEPARATED:
        mFront.put(ToothpickLattice.point(0, 3), 1);
        mFront.put(ToothpickLattice.point(3, 0), 3);
        break;
      case OPPOSITE:
        mFront.put(ToothpickLattice.point(-1, -1), 2);
        // Fall through: also place the first arc.
      default:
        mFront.put(ToothpickLattice.point(0, 0), 0);
        break;
    }
  }

  private void append(final Map<Long, Integer> next, final int cx, final int cy, final int dx, final int dy) {
    final int x = cx + Math.min(dx, 0);
    final int y = cy + Math.min(dy, 0);
    if (!mQuadrant || (x >= 0 && y >= 0)) {
      final long p = ToothpickLattice.point(x, y);
      if (!mOccupied.containsKey(p)) {
        final int d = dy > 0 ? (dx > 0 ? 0 : 1) : (dx < 0 ? 2 : 3);
        final Integer old = next.putIfAbsent(p, d);
        if (old != null && old != d) {
          throw new IllegalStateException("Two arcs proposed in the same square");
        }
      }
    }
  }

  private void extend(final Map<Long, Integer> next, final int x, final int y, final int dx, final int dy,
                      final int tx, final int ty) {
    // The boundary axes absorb exposed ends rather than launching new arcs.
    if ((!mQuadrant || (x > 0 && y > 0)) && mDegree.get(ToothpickLattice.point(x, y)) == 1) {
      append(next, x - dx, y - dy, dx - tx, dy - ty);
      append(next, x + dx, y + dy, -dx - tx, -dy - ty);
    }
  }

  private int orientation(final int x, final int y) {
    return mOccupied.getOrDefault(ToothpickLattice.point(x, y), -1);
  }

  private boolean heart(final int x, final int y, final int rotation) {
    for (final int[] cell : HEART) {
      int u = cell[0];
      int v = cell[1];
      for (int k = 0; k < rotation; ++k) {
        final int w = u;
        u = -v;
        v = w;
      }
      final int direction = cell[2] < 0 ? -1 : (cell[2] + rotation) & 3;
      if (orientation(x + u, y + v) != direction) {
        return false;
      }
    }
    return true;
  }

  private long statistic() {
    if (mMode == Mode.COUNT) {
      return mOccupied.size();
    }
    long count = 0;
    for (final Map.Entry<Long, Integer> e : mOccupied.entrySet()) {
      final int x = ToothpickLattice.x(e.getKey());
      final int y = ToothpickLattice.y(e.getKey());
      final int d = e.getValue();
      switch (mMode) {
        case CIRCLES:
          if (d == 2 && orientation(x + 1, y) == 3 && orientation(x, y + 1) == 1 && orientation(x + 1, y + 1) == 0) {
            ++count;
          }
          break;
        case DIAMONDS:
          if (d == 0 && orientation(x + 1, y) == 1 && orientation(x, y + 1) == 3 && orientation(x + 1, y + 1) == 2) {
            ++count;
          }
          break;
        default:
          if (heart(x, y, d)) {
            ++count;
          }
          break;
      }
    }
    return count;
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    mOccupied.putAll(mFront);
    for (final Map.Entry<Long, Integer> e : mFront.entrySet()) {
      final int dx = DX[e.getValue()];
      final int dy = DY[e.getValue()];
      final int cx = ToothpickLattice.x(e.getKey()) - Math.min(dx, 0);
      final int cy = ToothpickLattice.y(e.getKey()) - Math.min(dy, 0);
      mDegree.merge(ToothpickLattice.point(cx + dx, cy), 1, Integer::sum);
      mDegree.merge(ToothpickLattice.point(cx, cy + dy), 1, Integer::sum);
    }
    final Map<Long, Integer> next = new HashMap<>();
    for (final Map.Entry<Long, Integer> e : mFront.entrySet()) {
      final int dx = DX[e.getValue()];
      final int dy = DY[e.getValue()];
      final int cx = ToothpickLattice.x(e.getKey()) - Math.min(dx, 0);
      final int cy = ToothpickLattice.y(e.getKey()) - Math.min(dy, 0);
      extend(next, cx + dx, cy, dx, 0, 0, dy);
      extend(next, cx, cy + dy, 0, dy, dx, 0);
    }
    mFront = next;
    return Z.valueOf(statistic());
  }
}
