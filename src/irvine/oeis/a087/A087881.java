package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087881 a(n) = Prime[Prime[n-1]] + PrimePi[Abs[n - PrimePi[n-1]]].
 * @author Sean A. Irvine
 */
public class A087881 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    return Functions.PRIME.z(Functions.PRIME.l(mN++)).add(Functions.PRIME_PI.z(mN - Functions.PRIME_PI.l(mN - 1)));
  }
}
