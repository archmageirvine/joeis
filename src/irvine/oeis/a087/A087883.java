package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087883 a(n) = PrimePi[n-PrimePi[n-1]] + Prime[Abs[n - Prime[n-2]]].
 * @author Sean A. Irvine
 */
public class A087883 extends Sequence1 {

  // Using observation of R. J. Mathar

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ONE;
    }
    return Functions.PRIME.z(Functions.PRIME.l(mN - 1)).add(Functions.PRIME_PI.z(mN - Functions.PRIME_PI.l(mN - 1)));
  }
}
