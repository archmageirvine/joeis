package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * V- and L-shaped toothpick growth with a unique arrival at each exposed tip.
 * @author Gregory Morse
 */
public class PolytoothpickSequence extends Sequence0 {

  /** Initial shape and domain. */
  protected enum Mode {
    V, V_LINE, L, L_DOUBLE, L_QUADRANT
  }

  private static final int[] SQUARE_X = {1, 1, 0, -1, -1, -1, 0, 1};
  private static final int[] SQUARE_Y = {0, 1, 1, 1, 0, -1, -1, -1};
  private static final int[] HEXAGON_X = {1, 0, -1, -1, 0, 1};
  private static final int[] HEXAGON_Y = {0, 1, 1, 0, -1, -1};
  private static final int DIAGONALS = (1 << 1) | (1 << 3);

  private static final class Shape {
    private final long mCenter;
    private final int mDirection;

    private Shape(final long center, final int direction) {
      mCenter = center;
      mDirection = direction;
    }
  }

  private final Mode mMode;
  private final boolean mLShape;
  private final int[] mDx;
  private final int[] mDy;
  private final ToothpickLattice mVisited = new ToothpickLattice();
  private final Map<Long, Integer> mUsedEdges = new HashMap<>();
  private List<Shape> mFront;
  private long mTotal = 0;
  private boolean mStarted = false;

  /**
   * Construct the required V or L automaton.
   * @param mode initial shape and domain
   */
  protected PolytoothpickSequence(final Mode mode) {
    mMode = mode;
    mLShape = mode != Mode.V && mode != Mode.V_LINE;
    mDx = mLShape ? SQUARE_X : HEXAGON_X;
    mDy = mLShape ? SQUARE_Y : HEXAGON_Y;
    if (mode == Mode.L_DOUBLE) {
      mFront = List.of(new Shape(0, 2), new Shape(0, 6));
    } else if (mode == Mode.L_QUADRANT) {
      final long end = ToothpickLattice.point(1, 1);
      mVisited.add(0, 0);
      mUsedEdges.put(edge(0, end), 1 << 1);
      mFront = List.of(new Shape(end, 1));
    } else {
      mFront = List.of(new Shape(0, mLShape ? 2 : 0));
    }
  }

  private static long edge(final long a, final long b) {
    return ToothpickLattice.point(Math.min(ToothpickLattice.x(a), ToothpickLattice.x(b)),
      Math.min(ToothpickLattice.y(a), ToothpickLattice.y(b)));
  }

  private static int dirBit(final int d) {
    return 1 << (d & 3);
  }

  private int arm(final Shape s, final int side) {
    return (s.mDirection + side + mDx.length) % mDx.length;
  }

  private long tip(final long p, final int d) {
    return ToothpickLattice.point(ToothpickLattice.x(p) + mDx[d], ToothpickLattice.y(p) + mDy[d]);
  }

  private boolean inDomain(final Shape s) {
    if (mMode == Mode.V_LINE) {
      return 2L * ToothpickLattice.x(s.mCenter) + ToothpickLattice.y(s.mCenter) > 0;
    }
    if (mMode == Mode.L_QUADRANT) {
      for (int side = -1; side <= 1; side += 2) {
        final long q = tip(s.mCenter, arm(s, side));
        if (ToothpickLattice.x(q) < 0 || ToothpickLattice.y(q) < 0) {
          return false;
        }
      }
    }
    return true;
  }

  private void removeIntersections(final List<Shape> proposed) {
    final Map<Long, Integer> edges = new HashMap<>();
    final Map<Long, Integer> overlap = new HashMap<>();
    // A unit edge can only overlap an identical edge or cross the
    // other diagonal of its unit square away from their endpoints.
    for (final Shape s : proposed) {
      for (int side = -1; side <= 1; side += 2) {
        final int d = arm(s, side);
        final long p = edge(s.mCenter, tip(s.mCenter, d));
        final int bit = dirBit(d);
        final int old = edges.getOrDefault(p, 0);
        if ((old & bit) != 0) {
          overlap.merge(p, bit, (a, b) -> a | b);
        }
        edges.put(p, old | bit);
      }
    }
    proposed.removeIf(s -> {
      for (int side = -1; side <= 1; side += 2) {
        final int d = arm(s, side);
        final long p = edge(s.mCenter, tip(s.mCenter, d));
        final int bit = dirBit(d);
        final int conflicts = (d & 1) == 0 ? bit : DIAGONALS;
        if ((mUsedEdges.getOrDefault(p, 0) & conflicts) != 0 || (overlap.getOrDefault(p, 0) & bit) != 0
          || (edges.get(p) & (conflicts ^ bit)) != 0) {
          return true;
        }
      }
      return false;
    });
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    mTotal += mFront.size();
    for (final Shape s : mFront) {
      mVisited.add(ToothpickLattice.x(s.mCenter), ToothpickLattice.y(s.mCenter));
    }
    final Map<Long, Integer> arrivals = new HashMap<>();
    for (final Shape s : mFront) {
      for (int side = -1; side <= 1; side += 2) {
        final int d = arm(s, side);
        final long p = tip(s.mCenter, d);
        if (mLShape) {
          mUsedEdges.merge(edge(s.mCenter, p), dirBit(d), (a, b) -> a | b);
        }
        if (!mVisited.contains(ToothpickLattice.x(p), ToothpickLattice.y(p))) {
          arrivals.merge(p, d, (a, b) -> -1);
        }
      }
    }
    mFront = new ArrayList<>();
    for (final Map.Entry<Long, Integer> e : arrivals.entrySet()) {
      final long p = e.getKey();
      mVisited.add(ToothpickLattice.x(p), ToothpickLattice.y(p));
      if (e.getValue() >= 0) {
        final Shape s = new Shape(p, e.getValue());
        if (inDomain(s)) {
          mFront.add(s);
        }
      }
    }
    if (mLShape) {
      removeIntersections(mFront);
    }
    return Z.valueOf(mTotal);
  }
}
