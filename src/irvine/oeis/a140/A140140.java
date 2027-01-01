package irvine.oeis.a140;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a137.A137576;

/**
 * A140140 Positions of first appearances of odd primes in A137576.
 * @author Gregory Morse
 */
public class A140140 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A137576 mSeq = new A137576();
  private final Map<Z, Long> mPositions = new HashMap<>();
  private long mK = -1;

  @Override
  public Z next() {
    if (mK < 0) {
      mPrimes.next();
    }
    final Z p = mPrimes.next();
    while (!mPositions.containsKey(p)) {
      final Z v = mSeq.next();
      ++mK;
      if (v.compareTo(p) >= 0 && v.isProbablePrime()) {
        mPositions.putIfAbsent(v, mK);
      }
    }
    return Z.valueOf(mPositions.remove(p));
  }
}
