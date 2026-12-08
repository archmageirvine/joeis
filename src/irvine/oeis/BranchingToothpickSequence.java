package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Forking diagonal and honeycomb toothpick growth.
 * @author Gregory Morse
 */
public class BranchingToothpickSequence extends AbstractSequence {

  /** Initial configuration and lattice. */
  protected enum Seed {
    DIAGONAL, VERTICAL, CROSS, DIAGONAL_CROSS, HEXAGONAL, HONEYCOMB_CORNER
  }

  /** Statistic of the resulting planar graph. */
  protected enum Measure {
    TOOTHPICKS, POLYGONS, SHAPES, DISCOVERIES
  }

  private static final int[] SQUARE_X = {1, 1, 0, -1, -1, -1, 0, 1};
  private static final int[] SQUARE_Y = {0, 1, 1, 1, 0, -1, -1, -1};
  private static final int[] HEXAGON_X = {1, 0, -1, -1, 0, 1};
  private static final int[] HEXAGON_Y = {0, 1, 1, 0, -1, -1};
  private static final int[] HONEYCOMB_X = {1, 0, -1, -1, 0, 1};
  private static final int[] HONEYCOMB_Y = {1, 1, 1, -1, -1, -1};

  private static final class Pick {
    private final long mCenter;
    private final int mDirection;

    private Pick(final long center, final int direction) {
      mCenter = center;
      mDirection = direction;
    }
  }

  private static final class Proposals {
    private final int mDirection;
    private final int mParent;
    private int mMultiplicity = 1;
    private boolean mSameAxis = true;
    private boolean mSameParent = true;

    private Proposals(final int direction, final int parent) {
      mDirection = direction;
      mParent = parent;
    }

    private void add(final int direction, final int parent) {
      ++mMultiplicity;
      mSameAxis &= mDirection == direction;
      mSameParent &= mParent == parent;
    }
  }

  static long step(final long p, final int dx, final int dy) {
    return ToothpickLattice.point(ToothpickLattice.x(p) + dx, ToothpickLattice.y(p) + dy);
  }

  static int squareDirection(final long p, final long q) {
    final int dx = Integer.compare(ToothpickLattice.x(q), ToothpickLattice.x(p));
    final int dy = Integer.compare(ToothpickLattice.y(q), ToothpickLattice.y(p));
    for (int d = 0; d < SQUARE_X.length; ++d) {
      if (SQUARE_X[d] == dx && SQUARE_Y[d] == dy) {
        return d;
      }
    }
    throw new IllegalArgumentException();
  }

  static long squareEdge(final long p, final int d) {
    return step(p, 2 * SQUARE_X[d], 2 * SQUARE_Y[d]);
  }

  private final ToothpickLattice mCovered = new ToothpickLattice();
  private final Map<Long, Integer> mRays = new HashMap<>();
  private final boolean mTerminalHalves;
  private final boolean mCorner;
  private final Measure mMeasure;
  private final ToothpickFaces mFaces;
  private final int[] mDx;
  private final int[] mDy;
  private final int mAxes;
  private List<Pick> mFront = new ArrayList<>();
  private int mHalves = 0;
  private long mTotal = 0;
  private long mStage = 0;
  private boolean mInitial = true;

  /**
   * Construct the required seed and count.
   * @param seed initial configuration
   * @param terminalHalves retain terminal half-picks at conflicting diagonal centers
   * @param measure statistic to emit
   */
  protected BranchingToothpickSequence(final Seed seed, final boolean terminalHalves, final Measure measure) {
    super(measure == Measure.DISCOVERIES ? 1 : 0);
    mTerminalHalves = terminalHalves;
    mMeasure = measure;
    mFaces = measure == Measure.TOOTHPICKS ? null : new ToothpickFaces();
    mCorner = seed == Seed.HONEYCOMB_CORNER;
    mDx = mCorner ? HONEYCOMB_X : seed == Seed.HEXAGONAL ? HEXAGON_X : SQUARE_X;
    mDy = mCorner ? HONEYCOMB_Y : seed == Seed.HEXAGONAL ? HEXAGON_Y : SQUARE_Y;
    mAxes = mDx.length / 2;
    final int axis = seed == Seed.VERTICAL || seed == Seed.CROSS ? 2 : 1;
    if (mCorner) {
      mFront.add(new Pick(ToothpickLattice.point(1, 3), 0));
    } else if (seed == Seed.HEXAGONAL) {
      mFront.add(new Pick(0, 0));
    } else if (seed == Seed.CROSS || seed == Seed.DIAGONAL_CROSS) {
      for (int d = axis & 1; d < mDx.length; d += 2) {
        mFront.add(new Pick(ToothpickLattice.point(mDx[d], mDy[d]), d % mAxes));
      }
    } else {
      mFront.add(new Pick(0, axis));
    }
  }

  private long step(final long p, final int direction) {
    return step(p, mDx[direction], mDy[direction]);
  }

  private boolean covered(final long p) {
    return mCovered.contains(ToothpickLattice.x(p), ToothpickLattice.y(p));
  }

  private void cover(final long p) {
    mCovered.add(ToothpickLattice.x(p), ToothpickLattice.y(p));
  }

  private void tip(final long p, final int direction) {
    if (!covered(p)) {
      mRays.merge(p, direction, (a, b) -> -1);
    }
  }

  private void propose(final Map<Long, Proposals> next, final long p, final int d, final int parent) {
    final long c = step(p, d);
    if (mCorner) {
      final long q = step(c, d);
      if (ToothpickLattice.x(q) < 0 || ToothpickLattice.y(q) < 0) {
        return;
      }
    }
    final int axis = d % mAxes;
    final Proposals old = next.get(c);
    if (old == null) {
      next.put(c, new Proposals(axis, parent));
    } else {
      old.add(axis, parent);
    }
  }

  private void advance() {
    ++mStage;
    mTotal += mFront.size() + mHalves;
    for (final Pick s : mFront) {
      cover(s.mCenter);
    }
    for (final Pick s : mFront) {
      final long a = step(s.mCenter, s.mDirection);
      final long b = step(s.mCenter, s.mDirection + mAxes);
      tip(a, s.mDirection);
      tip(b, s.mDirection + mAxes);
      if (mFaces != null) {
        mFaces.add(a, b);
      }
    }
    // Close all contested endpoints before deciding which proposed
    // centers are blocked. The remaining tips are closed after this round.
    final Map<Long, Proposals> candidates = new HashMap<>();
    for (final Map.Entry<Long, Integer> e : mRays.entrySet()) {
      final long p = e.getKey();
      final int d = e.getValue();
      if (d < 0) {
        cover(p);
      } else if (!mCorner || (ToothpickLattice.x(p) > 0 && ToothpickLattice.y(p) > 0)) {
        propose(candidates, p, (d + mDx.length - 1) % mDx.length, d);
        propose(candidates, p, (d + 1) % mDx.length, d);
      }
    }
    final List<Long> terminalCenters = new ArrayList<>();
    mFront = new ArrayList<>();
    mHalves = 0;
    for (final Map.Entry<Long, Proposals> e : candidates.entrySet()) {
      final long p = e.getKey();
      final Proposals a = e.getValue();
      if (a.mMultiplicity <= 2 && a.mSameAxis) {
        if (!covered(p)) {
          mFront.add(new Pick(p, a.mDirection));
        } else if (mTerminalHalves) {
          ++mHalves;
          terminalCenters.add(p);
        }
      } else if (mTerminalHalves && a.mMultiplicity == 2 && a.mSameParent) {
        mHalves += 2;
        terminalCenters.add(p);
      }
    }
    mRays.keySet().forEach(this::cover);
    terminalCenters.forEach(this::cover);
    mRays.clear();
  }

  @Override
  public Z next() {
    if (mMeasure == Measure.DISCOVERIES) {
      do {
        advance();
      } while (!mFaces.discovered());
      return Z.valueOf(mStage);
    }
    if (mInitial) {
      mInitial = false;
      return Z.ZERO;
    }
    advance();
    switch (mMeasure) {
      case POLYGONS:
        return Z.valueOf(mFaces.bounded());
      case SHAPES:
        return Z.valueOf(mFaces.shapes().size());
      default:
        return Z.valueOf(mTotal);
    }
  }
}
