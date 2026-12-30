package irvine.oeis.a334;

import java.awt.Point;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A334232 T(n, k) is the number of steps from the point (0, 0) to the point (k, n) along the H-order curve; a negative value corresponds to moving backwards; square array T(n, k), n, k &gt;= 0 read by antidiagonals downwards.
 * @author Gregory Morse
 */
public class A334232 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A334232() {
    super(0, new MemoryFunctionInt2<Z>() {
      private final Point mForward = new Point();
      private final Point mBackward = new Point();
      private final Map<Point, Z> mRanks = new HashMap<>();
      private long mStep = 0;

      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0 && k == 0) {
          return Z.ZERO;
        }
        final Point target = new Point(k, n);
        while (!mRanks.containsKey(target)) {
          A334233.step(mForward, false);
          A334233.step(mBackward, true);
          mRanks.put(new Point(mForward), Z.valueOf(++mStep));
          mRanks.put(new Point(mBackward), Z.valueOf(-mStep));
        }
        return mRanks.remove(target);
      }
    });
  }
}
