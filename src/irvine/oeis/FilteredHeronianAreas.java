package irvine.oeis;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveHeronianTable.Triangle;

/**
 * Areas of Heronian triangles satisfying a condition on the sorted sides, semiperimeter and area.
 * @author Gregory Morse
 */
public class FilteredHeronianAreas extends Sequence1 {

  /** A test on a Heronian triangle with sides in increasing order. */
  @FunctionalInterface
  protected interface Condition {
    boolean accept(long a, long b, long c, long s, long area);
  }

  private final PrimitiveHeronianTable mTable = new PrimitiveHeronianTable();
  private final Condition mCondition;
  private final boolean mPrimitive;
  private Iterator<Long> mAreas = List.<Long>of().iterator();
  private int mLimit = 0;

  /** Retain multiplicities when enumerating primitive triangles only. */
  protected FilteredHeronianAreas(final boolean primitive, final Condition condition) {
    mPrimitive = primitive;
    mCondition = condition;
  }

  /** Distinct areas, including scaled triangles. */
  protected FilteredHeronianAreas(final Condition condition) {
    this(false, condition);
  }

  @Override
  public Z next() {
    while (!mAreas.hasNext()) {
      final int old = mLimit;
      mLimit = old == 0 ? 32 : Math.addExact(old, old / 2);
      final Collection<Long> chunk = mPrimitive ? new ArrayList<>() : new TreeSet<>();
      // Heron's product is at least s*(s-2), so an integral area is at least s-1.
      for (int s = 3; s <= mLimit + 1; ++s) {
        for (final Triangle t : mTable.atArea(s, mLimit)) {
          for (int k = 1; k * t.mArea * k <= mLimit; ++k) {
            if (k * t.mArea * k > old && mCondition.accept(k * t.mA, k * t.mB, k * t.mC, (long) k * s, k * t.mArea * k)) {
              chunk.add(k * t.mArea * k);
            }
            if (mPrimitive) {
              break;
            }
          }
        }
      }
      mAreas = mPrimitive ? chunk.stream().sorted().iterator() : chunk.iterator();
    }
    return Z.valueOf(mAreas.next());
  }
}
