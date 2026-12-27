package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000161;

/**
 * A140612 Integers k such that both k and k+1 are the sum of 2 squares.
 * @author Gregory Morse
 */
public class A140612 extends Sequence1 {

  private final A000161 mCounts = new A000161();
  private Z mPrevious = mCounts.next();
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z current = mCounts.next();
      final boolean accept = mPrevious.signum() > 0 && current.signum() > 0;
      mPrevious = current;
      if (accept) {
        return Z.valueOf(mN);
      }
    }
  }
}
