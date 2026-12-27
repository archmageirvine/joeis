package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001223;

/**
 * A176656 The positions of single (or isolated or non-twin) primes in A000040.
 * @author Gregory Morse
 */
public class A176656 extends Sequence1 {

  private final A001223 mGaps = new A001223();
  private long mN = 0;
  private boolean mTwin = false;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final boolean left = mTwin;
      mTwin = Z.TWO.equals(mGaps.next());
      if (!left && !mTwin) {
        return Z.valueOf(mN);
      }
    }
  }
}
