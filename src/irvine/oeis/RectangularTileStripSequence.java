package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts tilings of a strip by rectangular pieces.
 * @author Gregory Morse
 */
public class RectangularTileStripSequence extends Sequence0 {

  /** Rule for allowed tile dimensions. */
  public enum Mode {
    /** Square pieces with a given minimum side. */
    SQUARES,
    /** Rectangles of one prescribed area. */
    FIXED_AREA,
    /** All pieces have the same area, summed over possible areas. */
    EQUAL_AREA,
    /** Equal-arm V pieces in a fixed orientation. */
    STANDARD_V
  }

  private static final class PackedStrip {
    private final int mWidth;
    private final long mOnes;
    private final long[] mRows;
    private final List<long[][]> mPlacements = new ArrayList<>();
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Long, Z> mCounts = Map.of(0L, Z.ONE);

    private PackedStrip(final int width, final List<int[]> sizes, final int bits, final boolean vee) {
      mWidth = width;
      mRows = new long[width];
      long ones = 0;
      for (int r = 0; r < width; ++r) {
        final int offset = r * bits;
        mRows[r] = ((1L << bits) - 1) << offset;
        ones |= 1L << offset;
        final List<long[]> placements = new ArrayList<>();
        for (final int[] tile : sizes) {
          if (r + tile[0] <= width) {
            long fill = 0;
            for (int k = 0; k < tile[0]; ++k) {
              fill |= (long) (vee && k != 0 ? 1 : tile[1]) << (offset + k * bits);
            }
            final long mask = ((1L << (tile[0] * bits)) - 1) << offset;
            placements.add(new long[] {mask, fill});
          }
        }
        mPlacements.add(placements.toArray(new long[0][]));
      }
      mOnes = ones;
      mTotals.add(Z.ONE);
    }

    private Z count(final int n) {
      while (mTotals.size() <= n) {
        for (int r = 0; r < mWidth; ++r) {
          final Map<Long, Z> next = new HashMap<>();
          for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
            final long occupied = e.getKey();
            if ((occupied & mRows[r]) != 0) {
              next.merge(occupied, e.getValue(), Z::add);
            } else {
              for (final long[] p : mPlacements.get(r)) {
                if ((occupied & p[0]) == 0) {
                  next.merge(occupied | p[1], e.getValue(), Z::add);
                }
              }
            }
          }
          mCounts = next;
        }
        final Map<Long, Z> shifted = new HashMap<>();
        for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
          shifted.put(e.getKey() - mOnes, e.getValue());
        }
        mCounts = shifted;
        mTotals.add(mCounts.getOrDefault(0L, Z.ZERO));
      }
      return mTotals.get(n);
    }
  }

  private static final class Placement {
    private final Z mMask;
    private final Z mFill;

    private Placement(final Z mask, final Z fill) {
      mMask = mask;
      mFill = fill;
    }
  }

  private static final class Strip {
    private final int mWidth;
    private final PackedStrip mPacked;
    private final Z mOnes;
    private final Z[] mRows;
    private final List<List<Placement>> mPlacements;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Z, Z> mCounts = Map.of(Z.ZERO, Z.ONE);

    private Strip(final int width, final List<int[]> sizes, final boolean vee) {
      mWidth = width;
      int maxLength = 1;
      for (final int[] tile : sizes) {
        maxLength = Math.max(maxLength, tile[1]);
      }
      final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(maxLength);
      if ((long) bits * width < Long.SIZE) {
        mPacked = new PackedStrip(width, sizes, bits, vee);
        mRows = null;
        mPlacements = null;
        mOnes = null;
        return;
      }
      mPacked = null;
      final Z block = Z.ONE.shiftLeft(bits).subtract(1);
      mRows = new Z[width];
      mPlacements = new ArrayList<>(width);
      Z ones = Z.ZERO;
      for (int r = 0; r < width; ++r) {
        final int offset = r * bits;
        mRows[r] = block.shiftLeft(offset);
        ones = ones.setBit(offset);
        final List<Placement> placements = new ArrayList<>();
        for (final int[] tile : sizes) {
          if (r + tile[0] <= width) {
            final Z mask = Z.ONE.shiftLeft(tile[0] * bits).subtract(1).shiftLeft(offset);
            Z placed = Z.ZERO;
            for (int k = 0; k < tile[0]; ++k) {
              placed = placed.or(Z.valueOf(vee && k != 0 ? 1 : tile[1]).shiftLeft(offset + k * bits));
            }
            placements.add(new Placement(mask, placed));
          }
        }
        mPlacements.add(placements);
      }
      mOnes = ones;
      mTotals.add(Z.ONE);
    }

    private Z count(final int n) {
      if (mPacked != null) {
        return mPacked.count(n);
      }
      while (mTotals.size() <= n) {
        for (int r = 0; r < mWidth; ++r) {
          final Map<Z, Z> next = new HashMap<>();
          for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
            final Z occupied = e.getKey();
            if (!occupied.and(mRows[r]).isZero()) {
              next.merge(occupied, e.getValue(), Z::add);
            } else {
              for (final Placement p : mPlacements.get(r)) {
                if (occupied.and(p.mMask).isZero()) {
                  next.merge(occupied.or(p.mFill), e.getValue(), Z::add);
                }
              }
            }
          }
          mCounts = next;
        }
        final Map<Z, Z> shifted = new HashMap<>();
        for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
          // All row lengths are now positive. This decrements them
          // simultaneously, without a borrow between lanes.
          shifted.put(e.getKey().subtract(mOnes), e.getValue());
        }
        mCounts = shifted;
        mTotals.add(mCounts.getOrDefault(Z.ZERO, Z.ZERO));
      }
      return mTotals.get(n);
    }
  }

  private final int mWidth;
  private final Mode mMode;
  private final Strip mFixed;
  private final Map<Long, Strip> mPrimitiveAreas = new HashMap<>();
  private int mN = -1;

  /**
   * Define the shape constraints for the counted tilings.
   * @param width strip width
   * @param mode tile dimension rule
   * @param parameter minimum square side or prescribed area (ignored for equal area)
   */
  public RectangularTileStripSequence(final int width, final Mode mode, final int parameter) {
    if (width < 1 || mode != Mode.EQUAL_AREA && mode != Mode.STANDARD_V && parameter < 1) {
      throw new IllegalArgumentException("Invalid rectangle tiling dimensions");
    }
    mWidth = width;
    mMode = mode;
    if (mode == Mode.SQUARES || mode == Mode.STANDARD_V) {
      final List<int[]> sizes = new ArrayList<>();
      final boolean vee = mode == Mode.STANDARD_V;
      for (int k = vee ? 1 : parameter; k <= width; ++k) {
        sizes.add(new int[] {k, k});
      }
      mFixed = new Strip(width, sizes, vee);
    } else {
      mFixed = mode == Mode.FIXED_AREA ? rectangles(parameter) : null;
    }
  }

  private Strip rectangles(final long area) {
    final List<int[]> sizes = new ArrayList<>();
    for (int h = 1; h <= mWidth; ++h) {
      if (area % h == 0) {
        sizes.add(new int[] {h, Math.toIntExact(area / h)});
      }
    }
    return new Strip(mWidth, sizes, false);
  }

  private long primitiveArea(final long area) {
    long lcm = 1;
    for (int h = 2; h <= mWidth; ++h) {
      if (area % h == 0) {
        lcm = lcm / Functions.GCD.l(lcm, h) * h;
      }
    }
    return lcm;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mMode != Mode.EQUAL_AREA) {
      return mFixed.count(mN);
    }
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor((long) mWidth * mN).divisors()) {
      final long area = d.longValueExact();
      final long primitive = primitiveArea(area);
      final long scale = area / primitive;
      // In each row all piece lengths are multiples of scale, so
      // every piece starts at a multiple of scale. Compress the
      // horizontal direction, leaving the set of heights unchanged.
      if (mN % scale == 0) {
        final Strip strip = mPrimitiveAreas.computeIfAbsent(primitive, this::rectangles);
        total = total.add(strip.count((int) (mN / scale)));
      }
    }
    return total;
  }
}
