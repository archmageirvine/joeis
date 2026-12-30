package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a072.A072000;

/**
 * A303917 Number of ordered pairs of primes (p,q) such that p &lt; q &lt;= n and p*q &gt; n.
 * @author Gregory Morse
 */
public class A303917 extends Sequence1 {

  private long mN = 0;
  private A072000 mSemiprimes;

  @Override
  public Z next() {
    if (mSemiprimes == null) {
      mSemiprimes = new A072000();
    }
    final Z pi = Functions.PRIME_PI.z(++mN);
    return pi.multiply(pi.subtract(1)).divide2().subtract(mSemiprimes.next()).add(Functions.PRIME_PI.z(Z.valueOf(mN).sqrt()));
  }
}
