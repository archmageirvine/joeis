package irvine.oeis.a305;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A305575 List points (x,y) having integer coordinates, sorted first by radial coordinate r and in case of ties, by polar angle 0 &lt;= phi &lt; 2*Pi in a polar coordinate system. Sequence gives x-coordinates.
 * @author Gregory Morse
 */
public class A305575 extends Sequence0 {

  private final Deque<Z> mPending = new ArrayDeque<>();
  private final boolean mQuadrant;
  private long mNorm = -1;

  /**
   * Enumerate lattice points in order of squared radius, then polar angle.
   * @param quadrant restrict to the closed first quadrant
   */
  protected A305575(final boolean quadrant) {
    mQuadrant = quadrant;
  }

  /** Construct the sequence. */
  public A305575() {
    this(false);
  }

  protected Z value(final long x, final long y) {
    return Z.valueOf(x);
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      if (++mNorm == 0) {
        return value(0, 0);
      }
      final long r = Functions.SQRT.l(mNorm);
      for (int q = 0; q < (mQuadrant ? 1 : 4); ++q) {
        // Exclude the last axis if it starts the next quadrant.
        for (long x = r; x >= (mQuadrant ? 0 : 1); --x) {
          final long t = mNorm - x * x;
          final long y = Functions.SQRT.l(t);
          if (y * y == t) {
            mPending.add(value(q == 0 ? x : q == 1 ? -y : q == 2 ? -x : y,
              q == 0 ? y : q == 1 ? x : q == 2 ? -y : -x));
          }
        }
      }
    }
    return mPending.remove();
  }
}
