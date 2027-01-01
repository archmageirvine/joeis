package irvine.oeis.a095;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095113 a(1)=1. a(n) is the sum of n/d over all divisors d of n which are among a(1), ..., a(n-1).
 * @author Gregory Morse
 */
public class A095113 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private long mN;

  @Override
  public Z next() {
    Z sum = ++mN == 1 ? Z.ONE : Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (mSeen.contains(d)) {
        sum = sum.add(mN / d.longValue());
      }
    }
    mSeen.add(sum);
    return sum;
  }
}
