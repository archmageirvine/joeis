package irvine.oeis.a140;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a039.A039649;

/**
 * A140141 Positions of second appearances of primes in A039649.
 * @author Gregory Morse
 */
public class A140141 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A039649 mSeq = new A039649();
  private final Map<Z, Long> mPositions = new HashMap<>();
  private long mK = 0;

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    if (p.equals(Z.TWO)) {
      return Z.TWO;
    }
    while (!mPositions.containsKey(p)) {
      final Z v = mSeq.next();
      ++mK;
      if (v.compareTo(p) >= 0 && v.compareTo(mK) < 0 && v.isProbablePrime()) {
        mPositions.putIfAbsent(v, mK);
      }
    }
    return Z.valueOf(mPositions.remove(p));
  }
}
