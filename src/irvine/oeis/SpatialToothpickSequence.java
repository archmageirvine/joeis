package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts for toothpick growth on the cubic lattice, folded into one octant.
 * @author Gregory Morse
 */
public class SpatialToothpickSequence extends Sequence0 {

  /** Statistic of the current growth stage. */
  protected enum Mode {
    STICKS, BIRTHS, POINTS
  }

  /** Axes along which new toothpicks are placed. */
  protected enum Growth {
    CYCLIC, PAIRED
  }

  private static final int BITS = 20;
  private static final int AXES_SHIFT = 3 * BITS;
  private static final long MASK = (1L << BITS) - 1;
  private static final long POINT_MASK = (1L << AXES_SHIFT) - 1;
  private final Mode mMode;
  private final Growth mGrowth;
  private BitSet[][] mPlanes = new BitSet[16][];
  private List<Long> mFront = List.of(4L << AXES_SHIFT);
  private final Map<Long, Integer> mArrivals = new HashMap<>();
  private long mSticks = 0;
  private long mPoints = 1;
  private int mAxis = 2;
  private boolean mStarted = false;

  /**
   * Construct the required cyclic-axis growth statistic.
   * @param mode statistic of each stage
   */
  protected SpatialToothpickSequence(final Mode mode) {
    this(mode, Growth.CYCLIC);
  }

  /**
   * Construct the required cubic-lattice growth statistic.
   * @param mode statistic of each stage
   * @param growth rule for choosing the next axes
   */
  protected SpatialToothpickSequence(final Mode mode, final Growth growth) {
    mMode = mode;
    mGrowth = growth;
    cover(0);
  }

  private static int coord(final long p, final int axis) {
    return (int) (p >>> (axis * BITS) & MASK);
  }

  private static int weight(final long p) {
    return (coord(p, 0) > 0 ? 2 : 1) * (coord(p, 1) > 0 ? 2 : 1) * (coord(p, 2) > 0 ? 2 : 1);
  }

  private boolean covered(final long p) {
    final int z = coord(p, 2);
    final int y = coord(p, 1);
    if (z >= mPlanes.length) {
      return false;
    }
    final BitSet[] plane = mPlanes[z];
    return plane != null && y < plane.length && plane[y] != null && plane[y].get(coord(p, 0));
  }

  private void cover(final long p) {
    final int z = coord(p, 2);
    final int y = coord(p, 1);
    if (z >= mPlanes.length) {
      mPlanes = Arrays.copyOf(mPlanes, Math.max(z + 1, 2 * mPlanes.length));
    }
    BitSet[] plane = mPlanes[z];
    if (plane == null) {
      plane = new BitSet[Math.max(y + 1, 16)];
      mPlanes[z] = plane;
    } else if (y >= plane.length) {
      plane = Arrays.copyOf(plane, Math.max(y + 1, 2 * plane.length));
      mPlanes[z] = plane;
    }
    if (plane[y] == null) {
      plane[y] = new BitSet();
    }
    plane[y].set(coord(p, 0));
  }

  private void arrive(final long p, final int axisMask) {
    if (!covered(p)) {
      mArrivals.merge(p, axisMask, (a, b) -> 0);
    }
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    long births = 0;
    for (final long entry : mFront) {
      final long p = entry & POINT_MASK;
      final int axes = (int) (entry >>> AXES_SHIFT);
      births += (long) weight(p) * Integer.bitCount(axes);
      for (int mask = axes; mask != 0; mask &= mask - 1) {
        final int axis = Integer.numberOfTrailingZeros(mask);
        final long step = 1L << (axis * BITS);
        final int c = coord(p, axis);
        // A tip on the reflecting plane is touched from both sides.
        if (c == MASK) {
          throw new ArithmeticException("Cubic lattice coordinate overflow");
        }
        arrive(p + step, 1 << axis);
        if (c > 0) {
          arrive(p - step, c == 1 ? 0 : 1 << axis);
        }
      }
    }
    mSticks += births;
    mAxis = (mAxis + 1) % 3;
    final List<Long> next = new ArrayList<>();
    for (final Map.Entry<Long, Integer> e : mArrivals.entrySet()) {
      final long p = e.getKey();
      cover(p);
      mPoints += weight(p);
      final int arrival = e.getValue();
      if (arrival != 0) {
        final int axes = mGrowth == Growth.CYCLIC ? 1 << mAxis : 7 ^ arrival;
        next.add(p | (long) axes << AXES_SHIFT);
      }
    }
    mArrivals.clear();
    mFront = next;
    switch (mMode) {
      case BIRTHS:
        return Z.valueOf(births);
      case POINTS:
        return Z.valueOf(mPoints);
      default:
        return Z.valueOf(mSticks);
    }
  }
}
