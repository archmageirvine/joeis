package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * A002182 Highly composite numbers: numbers n where d(n), the number of divisors of n (A000005), increases to a record.
 * @author Sean A. Irvine
 */
public class A002182 extends Sequence1 {

  // It suffices to test the least number of each prime signature.
  private final A025487 mCandidates = new A025487();
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z n = mCandidates.next();
      final Z d = Functions.SIGMA0.z(n);
      if (d.compareTo(mMax) > 0) {
        mMax = d;
        return n;
      }
    }
  }
}
