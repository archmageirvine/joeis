package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;

/**
 * A363944 Mean of the multiset of prime indices of n, rounded up.
 * @author Gregory Morse
 */
public class A363944 extends Sequence1 {

  private final A056239 mWeight = new A056239();
  private long mN = 0;

  @Override
  public Z next() {
    final Z sum = mWeight.next();
    return ++mN == 1 ? Z.ZERO : sum.subtract(1).divide(Functions.BIG_OMEGA.z(mN)).add(1);
  }
}
