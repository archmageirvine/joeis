package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002182;

/**
 * A350049 a(1) = 1; for n &gt; 1, a(n) is the smallest number with at least as many divisors as 2*a(n-1).
 * @author Georg Fischer
 */
public class A350049 extends Sequence1 {

  private final A002182 mRecords = new A002182();
  private Z mA = null;

  @Override
  public Z next() {
    // Doubling strictly increases the divisor count, so continue at the next record.
    final Z target = mA == null ? Z.ONE : Functions.SIGMA0.z(mA.multiply2());
    do {
      mA = mRecords.next();
    } while (Functions.SIGMA0.z(mA).compareTo(target) < 0);
    return mA;
  }
}
