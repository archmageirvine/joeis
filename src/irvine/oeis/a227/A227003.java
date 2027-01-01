package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.HeronianAreaStream;
import irvine.oeis.Sequence1;

/**
 * A227003 Number of primitive Heronian triangles with area 6n.
 * @author Gregory Morse
 */
public class A227003 extends Sequence1 {

  private final HeronianAreaStream mAreas = new HeronianAreaStream();
  private long mArea = 0;
  private long mNext = 0;

  @Override
  public Z next() {
    mArea += 6;
    long count = 0;
    while (mNext <= mArea) {
      if (mNext == mArea) {
        ++count;
      }
      mNext = mAreas.next().longValueExact();
    }
    return Z.valueOf(count);
  }
}
