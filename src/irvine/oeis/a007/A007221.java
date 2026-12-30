package irvine.oeis.a007;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A007221 Almost-convex polygons of perimeter 2n on square lattice.
 * @author Gregory Morse
 */
public class A007221 extends AbstractSequence {

  private final int mExcess;
  private int mN;

  protected A007221(final int excess) {
    super(4 + 2 * excess);
    mExcess = excess;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A007221() {
    this(2);
  }

  // At a vertical cut each exposed end stores the index of its
  // partner plus one. Slot 0 carries the vertical edge in a column.
  private final Map<String, Z[]> mCache = new HashMap<>();

  private Z column(final char[] ends, final int width, final int budget) {
    // At least two horizontal edges are required per remaining column.
    if (budget < 0) {
      return Z.ZERO;
    }
    int lower = 0;
    int first = 0;
    for (int k = 1; k < ends.length; ++k) {
      if (ends[k] != 0) {
        if (first == 0) {
          first = k;
        } else {
          lower += k - first;
          first = 0;
        }
      }
    }
    if (lower > budget) {
      return Z.ZERO;
    }
    ends[0] = (char) width;
    final String key = new String(ends);
    ends[0] = 0;
    final Z[] counts = mCache.computeIfAbsent(key, k -> new Z[2 * (ends.length + mExcess) + 1]);
    if (counts[budget] == null) {
      counts[budget] = visit(ends, 1, width, budget + 2);
    }
    return counts[budget];
  }

  private Z visit(final char[] ends, final int k, final int width, final int left) {
    if (left < 0) {
      return Z.ZERO;
    }
    if (k == ends.length) {
      if (width > 0 && ends[0] == 0) {
        for (final char e : ends) {
          if (e != 0) {
            return column(ends, width - 1, left);
          }
        }
      }
      return Z.ZERO;
    }
    final char up = ends[0];
    final char side = ends[k];
    if (up == 0 && side == 0) {
      Z sum = visit(ends, k + 1, width, left);
      if (width > 0 && k + 1 < ends.length) {
        ends[0] = (char) (k + 1);
        ends[k] = 1;
        sum = sum.add(visit(ends, k + 1, width, left - 2));
        ends[0] = 0;
        ends[k] = 0;
      }
      return sum;
    }
    if (up == k + 1) {
      // Only the last join may close a circuit.
      if (width != 0 || left != 2) {
        return Z.ZERO;
      }
      for (int j = k + 1; j < ends.length; ++j) {
        if (ends[j] != 0) {
          return Z.ZERO;
        }
      }
      return Z.ONE;
    }
    ends[0] = 0;
    ends[k] = 0;
    Z sum = Z.ZERO;
    if (up != 0 && side != 0) {
      ends[up - 1] = side;
      ends[side - 1] = up;
      sum = visit(ends, k + 1, width, left);
      ends[up - 1] = 1;
      ends[side - 1] = (char) (k + 1);
    } else {
      final char mate = up == 0 ? side : up;
      if (width > 0) {
        ends[k] = mate;
        ends[mate - 1] = (char) (k + 1);
        sum = visit(ends, k + 1, width, left - 1);
        ends[k] = 0;
      }
      if (k + 1 < ends.length) {
        ends[0] = mate;
        ends[mate - 1] = 1;
        sum = sum.add(visit(ends, k + 1, width, left - 1));
      }
      ends[mate - 1] = up == 0 ? (char) (k + 1) : 1;
    }
    ends[0] = up;
    ends[k] = side;
    return sum;
  }

  private Z strip(final int height, final int width) {
    return height < 1 ? Z.ZERO : column(new char[height + 2], width, 2 * (mN - width));
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    final int span = mN - mExcess;
    for (int h = 1; h <= span / 2; ++h) {
      final int w = span - h;
      if ((h + 1L) * (w + 1) >= 2L * mN) {
        // Second difference removes translations missing either horizontal side.
        final Z exact = strip(h, w).subtract(strip(h - 1, w).multiply2()).add(strip(h - 2, w));
        sum = sum.add(h == w ? exact : exact.multiply2());
      }
    }
    return sum;
  }
}
