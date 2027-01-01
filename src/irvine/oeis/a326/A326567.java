package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.oeis.a056.A056239;

/**
 * A326567 Numerator of the average of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A326567 extends Sequence2 {

  private final A056239 mWeight = new A056239();
  private long mN = 1;

  /**
   * Average prime index, counting multiplicities.
   * @param n integer greater than one
   * @return the average
   */
  public Q mean(final long n) {
    return new Q(mWeight.a(n), Functions.BIG_OMEGA.z(n));
  }

  @Override
  public Z next() {
    return mean(++mN).num();
  }
}
