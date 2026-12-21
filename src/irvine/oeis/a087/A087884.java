package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087884 a(n) = PrimePi[PrimePi[n-1]] + Prime[Abs[n - Prime[n-1]]].
 * @author Sean A. Irvine
 */
public class A087884 extends AbstractSequence {

  private long mN = 3;

  /** Construct the sequence. */
  public A087884() {
    super(4);
  }

  @Override
  public Z next() {
    return Functions.PRIME_PI.z(Functions.PRIME_PI.l(mN++)).add(Functions.PRIME.z(Math.abs(Functions.PRIME.l(mN - 1) - mN)));
  }
}
