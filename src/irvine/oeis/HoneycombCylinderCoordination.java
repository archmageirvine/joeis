package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts distance shells in quotients of the honeycomb grid by a translation.
 * @author Gregory Morse
 */
public class HoneycombCylinderCoordination extends UpperLeftTriangle {

  private final int mU;
  private final int mV;
  private final int mShift;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the table for translation (u*n+shift, v*n).
   * @param offset sequence offset
   * @param first first cylinder parameter
   * @param u first coefficient of the translation
   * @param v second coefficient of the translation
   * @param shift shift of the first component
   */
  protected HoneycombCylinderCoordination(final int offset, final int first, final int u, final int v, final int shift) {
    super(offset, first, 0, 1);
    mU = u;
    mV = v;
    mShift = shift;
    hasRAM(true);
  }

  private static final class Strip {
    private final int mU;
    private final int mV;
    private final Set<Long> mSeen = new HashSet<>();
    private Set<Long> mFrontier = Set.of(0L);
    private final List<Z> mCounts = new ArrayList<>();

    private Strip(final int u, final int v) {
      mU = u;
      mV = v;
      mSeen.add(0L);
      mCounts.add(Z.ONE);
    }

    private void add(final Set<Long> next, final int x, final int y, final int part) {
      final int q = Math.floorDiv(x, mU);
      final long j = Math.floorMod(x, mU);
      final int k = Math.subtractExact(y, Math.multiplyExact(q, mV));
      final long key = ((2 * j + part) << Integer.SIZE) | (k & 0xFFFFFFFFL);
      if (mSeen.add(key)) {
        next.add(key);
      }
    }

    private Z count(final int distance) {
      while (distance >= mCounts.size()) {
        final Set<Long> next = new HashSet<>();
        for (final long p : mFrontier) {
          final int x = (int) (p >>> 33);
          final int y = (int) p;
          final int part = (int) (p >>> Integer.SIZE) & 1;
          final int step = 2 * part - 1;
          // A(x,y) meets B(x,y), B(x-1,y), B(x,y-1).
          add(next, x, y, 1 - part);
          add(next, x + step, y, 1 - part);
          add(next, x, y + step, 1 - part);
        }
        mFrontier = next;
        mCounts.add(Z.valueOf(next.size()));
      }
      return mCounts.get(distance);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mStrips.computeIfAbsent(n, r -> new Strip(mU * r + mShift, mV * r)).count(k);
  }
}
