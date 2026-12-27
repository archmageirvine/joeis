package irvine.oeis.a364;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A364054 a(1) = 1; for n &gt; 1, a(n) is the least positive integer not already in the sequence such that a(n) == a(n-1) (mod prime(n-1)).
 * @author Gregory Morse
 */
public class A364054 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      mSeen.add(mA);
    } else {
      final Z p = mPrimes.next();
      mA = mA.subtract(1).mod(p).add(1);
      while (!mSeen.add(mA)) {
        mA = mA.add(p);
      }
    }
    return mA;
  }
}
