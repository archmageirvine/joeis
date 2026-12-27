package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a027.A027750;

/**
 * A240698 Partial sums of divisors of n, cf. A027750.
 * @author Gregory Morse
 */
public class A240698 extends Sequence1 {

  private final A027750 mDivisors = new A027750();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z d = mDivisors.next();
    mSum = d.equals(Z.ONE) ? d : mSum.add(d);
    return mSum;
  }
}
