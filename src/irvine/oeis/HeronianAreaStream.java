package irvine.oeis;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveHeronianTable.Triangle;

/**
 * Sort the areas of primitive Heronian triangles.
 * @author Gregory Morse
 */
public class HeronianAreaStream extends Sequence1 {

  private final PrimitiveHeronianTable mTable = new PrimitiveHeronianTable();
  private Iterator<Long> mAreas = List.<Long>of().iterator();
  private int mLimit = 0;

  @Override
  public Z next() {
    while (!mAreas.hasNext()) {
      final int old = mLimit;
      mLimit = old == 0 ? 32 : Math.addExact(old, old / 2);
      final List<Long> chunk = new ArrayList<>();
      // At semiperimeter s the gap product is at least s-2.
      // Thus any integral area is at least s-1.
      for (int s = 3; s <= mLimit + 1; ++s) {
        for (final Triangle t : mTable.atArea(s, mLimit)) {
          if (t.mArea > old && t.mArea <= mLimit) {
            chunk.add(t.mArea);
          }
        }
      }
      chunk.sort(null);
      mAreas = chunk.iterator();
    }
    return Z.valueOf(mAreas.next());
  }
}
