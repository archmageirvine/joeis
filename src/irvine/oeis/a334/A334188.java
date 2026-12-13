package irvine.oeis.a334;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.UCurve;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.Pair;

/**
 * A334188 T(n, k) is the number of steps from the point (0, 0) to the point (k, n) along the space filling curve U described in Comments section; a negative value corresponds to moving backwards; square array T(n, k), n, k &gt;= 0 read by antidiagonals downwards.
 * @author Gregory Morse
 */
public class A334188 extends UpperLeftTriangle {

  private final UCurve mForward = new UCurve(false);
  private final UCurve mBackward = new UCurve(true);
  private final Map<Pair<Long, Long>, Long> mTimes = new HashMap<>();
  private long mDistance = 0;

  /** Construct the sequence. */
  public A334188() {
    mTimes.put(mForward.point(), 0L);
  }

  @Override
  public Z matrixElement(final int y, final int x) {
    final Pair<Long, Long> target = new Pair<>((long) x, (long) y);
    while (!mTimes.containsKey(target)) {
      ++mDistance;
      mTimes.put(mForward.move(), mDistance);
      mTimes.put(mBackward.move(), -mDistance);
    }
    return Z.valueOf(mTimes.get(target));
  }
}
