package irvine.oeis.a126;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064389;

/**
 * A126712 Height of steps in Recam\u00e1n's sequence A064389.
 * @author Gregory Morse
 */
public class A126712 extends Sequence1 {

  private final A064389 mSeq = new A064389();
  private final Map<Long, Long> mHeights = new HashMap<>();
  private long mPrev = 0;
  private long mHeight = -1;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (!mHeights.containsKey(mN)) {
      final long t = mSeq.next().longValueExact();
      mHeight += Long.compare(t, mPrev);
      mHeights.put(t, mHeight);
      mPrev = t;
    }
    return Z.valueOf(mHeights.remove(mN));
  }
}
